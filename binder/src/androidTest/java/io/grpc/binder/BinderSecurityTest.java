import io.grpc.StatusRuntimeException;
 * you may not use this file except in compliance with the License.
  }
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
    }
                  public ListenableFuture<Status> checkAuthorizationAsync(int uid) {
    String errorMessage = "something went wrong";

import androidx.test.ext.junit.runners.AndroidJUnit4;
        ClientCalls.blockingUnaryCall(channel, method, CallOptions.DEFAULT, null);
    }
import java.util.HashMap;

 *
import io.grpc.ServerCallHandler;
import io.grpc.protobuf.lite.ProtoLiteUtils;
                    return Futures.immediateFuture(Status.OK);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    createChannel(SecurityPolicies.serverInternalOnly(), policy((uid) -> false));

  public void testFailedFuturesPropagateOriginalException() throws Exception {
    assertThat(methods).isNotEmpty();
 *
      serverBuilder.addService(serviceDefinition);
import io.grpc.ManagedChannel;
                "foo",
  private void createChannel() throws Exception {
  public void testFailedFuturesAreNotCachedPermanently() throws Exception {
import java.util.List;
    };
  private final class CountingServerInterceptor implements ServerInterceptor {
      return next.startCall(call, headers);
 */
  @Test
        builder.addMethod(method, callHandler);

            MethodDescriptor.newBuilder(marshaller, marshaller)
    assertCallFailure(method, Status.INTERNAL);
import java.util.ArrayList;
  }
                .setFullMethodName(name)
                    }


        SecurityPolicies.internalOnly());
    for (MethodDescriptor<Empty, Empty> method : methods.values()) {
    for (ServerServiceDefinition serviceDefinition : serviceDefinitions) {
 * Unless required by applicable law or agreed to in writing, software

            .build(),
            allowed -> allowed ? Status.OK : Status.PERMISSION_DENIED,
      public ListenableFuture<Status> checkAuthorizationAsync(int uid) {
}
    countingServerInterceptor = new CountingServerInterceptor();
  @Test
                  respObserver.onCompleted();
import org.junit.Test;
 * distributed under the License is distributed on an "AS IS" BASIS,
    return new AsyncSecurityPolicy() {
    createChannel(
import android.content.Context;
 * You may obtain a copy of the License at
    StatusRuntimeException sre = assertCallFailure(method, Status.INTERNAL);
import org.junit.Before;
 *     http://www.apache.org/licenses/LICENSE-2.0
                })
 * Licensed under the Apache License, Version 2.0 (the "License");
            ServerCalls.asyncUnaryCall(

import java.util.concurrent.atomic.AtomicReference;
      IBinderReceiver receiver,
    assertThat(methods).isNotEmpty();

  @Test
                  @Override
      if (method.getServiceName().equals("bar")) {
            .servicePolicy(
      ServerSecurityPolicy serverPolicy) {
import com.google.protobuf.Empty;
    return serverBuilder.build();
  List<ServerServiceDefinition> serviceDefinitions = new ArrayList<>();
import com.google.common.util.concurrent.ListenableFuture;
  private static AsyncSecurityPolicy asyncPolicy(
                .setType(MethodDescriptor.MethodType.UNARY)
        SecurityPolicies.internalOnly());
import java.util.Map;
            func.apply(uid),
    try {

        SecurityPolicies.internalOnly());
        SecurityPolicies.internalOnly());
        ServerSecurityPolicy.newBuilder()
  @Test
    @Override
    createChannel(
      }
    }
                  @Override
      return sre;
  public void tearDown() throws Exception {
  }
      if (method.getServiceName().equals("bar")) {
  public void setupServiceDefinitionsAndMethods() {
    assertThat(countingServerInterceptor.numInterceptedCalls).isEqualTo(2);
  @Test
import static org.junit.Assert.fail;
    createChannel(
                })
    for (MethodDescriptor<Empty, Empty> method : methods.values()) {
            .servicePolicy("bar", policy((uid) -> false))
      }
  }
  }
                });
            .servicePolicy("foo", policy((uid) -> false))
            .build(),
            .build(),
                    if (firstAttempt.getAndSet(false)) {
import io.grpc.ServerCall;
      } else {
import io.grpc.Metadata;
        ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
  }
  @After
      fail("Expected call to " + method.getFullMethodName() + " to fail but it succeeded.");
                new AsyncSecurityPolicy() {
            .build(),
    MethodDescriptor<Empty, Empty> method = methods.get("foo/method0");
import io.grpc.stub.ServerCalls;
                  respObserver.onNext(req);
      throw new AssertionError(); // impossible
                new AsyncSecurityPolicy() {
      assertThat(sre.getStatus().getCode()).isEqualTo(status.getCode());
  private Server buildServer(
                  }
import io.grpc.Server;
      assertCallFailure(method, Status.PERMISSION_DENIED);

            .servicePolicy(
                    return Futures.immediateFailedFuture(originalException);
        ServerSecurityPolicy.newBuilder()
      AndroidComponentAddress listenAddr,
                  public ListenableFuture<Status> checkAuthorizationAsync(int uid) {
                    return Futures.immediateFuture(Status.OK);
      ClientCalls.blockingUnaryCall(channel, method, CallOptions.DEFAULT, null);
            .servicePolicy("foo", policy((uid) -> true))

  public void testPerServicePolicy() throws Exception {
        ServerSecurityPolicy.newBuilder()
    } catch (StatusRuntimeException sre) {
  public void testCancelledFuturesAreNotCachedPermanently() throws Exception {

      serviceDefinitions.add(builder.build());

      assertCallSuccess(method);
    }
        ServerSecurityPolicy.newBuilder()

        addr,
                new AsyncSecurityPolicy() {
import com.google.common.util.concurrent.Futures;
  public void testClientDoesntTrustServer() throws Exception {
    BinderServerBuilder serverBuilder = BinderServerBuilder.forAddress(listenAddr, receiver);
    for (MethodDescriptor<Empty, Empty> method : methods.values()) {
    if (channel != null) {
  String[] serviceNames = new String[] {"foo", "bar", "baz"};
  }
    for (String serviceName : serviceNames) {
import androidx.test.core.app.ApplicationProvider;
        assertCallFailure(method, Status.PERMISSION_DENIED);
            .servicePolicy("foo", asyncPolicy((uid) -> Futures.immediateFuture(true)))
    MethodDescriptor.Marshaller<Empty> marshaller =
import io.grpc.ServerInterceptor;
    }
            .servicePolicy(
  CountingServerInterceptor countingServerInterceptor;
public final class BinderSecurityTest {

        .isNotNull();
        assertCallSuccess(method);
  @Test
    }
    for (MethodDescriptor<Empty, Empty> method : methods.values()) {
        ProtoLiteUtils.marshaller(Empty.getDefaultInstance());
      }
    createChannel(SecurityPolicies.serverInternalOnly(), SecurityPolicies.internalOnly());

 * Copyright 2020 The gRPC Authors
  @Test
  public void testServerDisallowsCalls() throws Exception {
      for (int i = 0; i < 2; i++) {
  List<MethodDescriptor<Empty, Empty>> calls = new ArrayList<>();
                channel, method, CallOptions.DEFAULT, Empty.getDefaultInstance()))
                      return Futures.immediateFailedFuture(new IllegalStateException());
        // Add two methods to the service.
            .servicePolicy("bar", asyncPolicy((uid) -> Futures.immediateFuture(false)))
  }
  Map<String, MethodDescriptor<Empty, Empty>> methods = new HashMap<>();
@RunWith(AndroidJUnit4.class)
    }
        SecurityPolicies.internalOnly());
    };
        BinderChannelBuilder.forAddress(addr, appContext).securityPolicy(channelPolicy).build();
                "foo",
        assertCallSuccess(method);
        ServerSecurityPolicy.newBuilder()
  @CanIgnoreReturnValue
        MethodDescriptor<Empty, Empty> method =
        ServerCallHandler<Empty, Empty> callHandler =
                      return Futures.immediateCancelledFuture();
        SecurityPolicies.internalOnly());
                    }
    for (MethodDescriptor<Empty, Empty> method : methods.values()) {
  private static SecurityPolicy policy(Function<Integer, Boolean> func) {
            .build(),
  }

  }
    return new SecurityPolicy() {
    MethodDescriptor<Empty, Empty> method = methods.get("foo/method0");
                .build();
  }
import io.grpc.Status;
 * limitations under the License.
    // Only the foo calls should have made it to the user interceptor.

    assertThat(methods).isNotEmpty();
import javax.annotation.Nullable;
    serverBuilder.securityPolicy(serverPolicy);

            .servicePolicy("bar", policy((uid) -> false))
      try {
    AndroidComponentAddress addr = HostServices.allocateService(appContext);
    MethodDescriptor<Empty, Empty> method = methods.get("foo/method0");
    HostServices.awaitServiceShutdown();

import io.grpc.stub.ClientCalls;

        return Futures.transform(
    }
    assertThat(countingServerInterceptor.numInterceptedCalls).isEqualTo(0);
      public Status checkAuthorization(int uid) {
    int numInterceptedCalls;
 * See the License for the specific language governing permissions and

        // Ignore.
      numInterceptedCalls += 1;

import com.google.common.util.concurrent.MoreExecutors;
    assertCallFailure(method, Status.INTERNAL);
        ServerSecurityPolicy.newBuilder()
            .setServerFactory((service, receiver) -> buildServer(addr, receiver, serverPolicy))
      }
                })
            .build(),
  }
      }
  public void testSecurityInterceptorIsClosestToTransport() throws Exception {
                  @Override
      } catch (StatusRuntimeException sre) {
            .servicePolicy("foo", policy((uid) -> true))
    IllegalStateException originalException = new IllegalStateException(errorMessage);
  }
    channel =

    }
                "foo",
  @Nullable ManagedChannel channel;
        ServerSecurityPolicy.newBuilder()
    serverBuilder.intercept(countingServerInterceptor);
    createChannel();
    assertCallSuccess(method);

  }
import org.junit.runner.RunWith;
            .build(),
      assertCallFailure(method, Status.PERMISSION_DENIED);
      channel.shutdownNow();
                  public ListenableFuture<Status> checkAuthorizationAsync(int uid) {

/*
    assertCallSuccess(method);
    createChannel(
  public void testPerServicePolicyAsync() throws Exception {
    AtomicReference<Boolean> firstAttempt = new AtomicReference<>(true);
                  }
                  }
        String name = serviceName + "/method" + i;
    for (MethodDescriptor<Empty, Empty> method : methods.values()) {
                  calls.add(method);
    }
        SecurityPolicies.internalOnly());
package io.grpc.binder;
        assertCallFailure(method, Status.PERMISSION_DENIED);

            ClientCalls.blockingUnaryCall(
            .servicePolicy("baz", policy((uid) -> false))
      } else {
      MethodDescriptor<Empty, Empty> method, Status status) {
import com.google.common.base.Function;
  @Before

    assertThat(methods).isNotEmpty();
    createChannel(
      Function<Integer, ListenableFuture<Boolean>> func) {

                (req, respObserver) -> {

        HostServices.serviceParamsBuilder()
 *
  }
  }
            .build());
import org.junit.After;
        return func.apply(uid) ? Status.OK : Status.PERMISSION_DENIED;
  @Test
                    if (firstAttempt.getAndSet(false)) {
import io.grpc.ServerServiceDefinition;
            .servicePolicy("baz", policy((uid) -> false))
import com.google.errorprone.annotations.CanIgnoreReturnValue;
    assertThat(
    assertThat(methods).isNotEmpty();
  private final Context appContext = ApplicationProvider.getApplicationContext();
    }
import io.grpc.CallOptions;
    createChannel(
  private void createChannel(ServerSecurityPolicy serverPolicy, SecurityPolicy channelPolicy)
  private StatusRuntimeException assertCallFailure(
    HostServices.configureService(
import io.grpc.MethodDescriptor;
  @Test
      }
      throws Exception {
                .setSampledToLocalTracing(true)
  }
  }
    AtomicReference<Boolean> firstAttempt = new AtomicReference<>(true);
      @Override
    assertThat(sre.getStatus().getDescription()).contains(errorMessage);

import static com.google.common.truth.Truth.assertThat;
      @Override
  private void assertCallSuccess(MethodDescriptor<Empty, Empty> method) {
      ServerServiceDefinition.Builder builder = ServerServiceDefinition.builder(serviceName);
        methods.put(name, method);
            .servicePolicy("bar", policy((uid) -> false))
    createChannel(
  }
  public void testAllowedCall() throws Exception {

            MoreExecutors.directExecutor());
