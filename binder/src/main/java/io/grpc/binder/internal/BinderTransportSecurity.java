      Futures.addCallback(
 * You may obtain a copy of the License at
    }
                serviceAuthorization.remove(serviceName, authorization);
        ServerCallHandler<ReqT, RespT> next) {
              }
     * <p>This method never throws an exception. If the execution of the security policy check
      //
  /**
      ListenableFuture<Status> authorization =
    /**
import com.google.common.util.concurrent.ListenableFuture;
   *
     * Returns whether the given Android UID is authorized to access a particular service.
import java.util.concurrent.Executor;
        Executor executor,
 * you may not use this file except in compliance with the License.
            public void onSuccess(Status authStatus) {
 * Copyright 2020 The gRPC Authors
   * allowing implementations of authorization logic that involves slow or asynchronous calls
import com.google.common.util.concurrent.Futures;
            @Override
          new FutureCallback<Status>() {
   *
     * fails, a failed future with such exception is returned.
  @Internal
            },
    private final ServerPolicyChecker serverPolicyChecker;
 */
    private final Executor executor;
          },
        ListenableFuture<Status> authStatusFuture,
            }
   * Install a security policy on an about-to-be created server.
  /**
     * @param uid The Android UID to authenticate.
              }
   * lifetime of a single transport.
        return new ServerCall.Listener<ReqT>() {};
        Futures.addCallback(
import com.google.common.util.concurrent.MoreExecutors;
        ServerCall<ReqT, RespT> call,
   * Decides whether a given Android UID is authorized to access some resource.
import io.grpc.Status;
    @Override
      Executor executor) {
        if (message != null) {
      this.serverPolicyChecker = serverPolicyChecker;
      }
      TransportAuthorizationState transportAuthState =
   * auth interceptor to confirm accept or reject calls.
  }
      Attributes.Builder builder,
      // depend on. This was a non-issue in the past with synchronous policy checks due to the
        Metadata headers,
      }
 * <p>Attaches authorization state to a newly-created transport, and contains a ServerInterceptor
      this.uid = uid;
          call.getAttributes().get(TRANSPORT_AUTHORIZATION_STATE);
import java.util.concurrent.ConcurrentHashMap;
   */
  }
import io.grpc.ServerCall;
    serverBuilder.intercept(new ServerAuthInterceptor());
  }
import com.google.errorprone.annotations.CheckReturnValue;
 *
    private <ReqT, RespT> ServerCall.Listener<ReqT> newServerCallListenerForPendingAuthResult(

            authStatusFuture, transportAuthState.executor, call, headers, next);
      Status authStatus;
   * @param remoteUid The remote UID of the transport.
                return;
   * @param builder The {@link Attributes.Builder} for the transport being created.
import io.grpc.ServerBuilder;
    /** Get whether we're authorized to make this call. */
      }
        .set(GrpcAttributes.ATTR_SECURITY_LEVEL, SecurityLevel.PRIVACY_AND_INTEGRITY);
  /**
   * Attach the given security policy to the transport attributes being built. Will be used by the
        call.close(authStatus, new Metadata());
        return next.startCall(call, headers);
          // failed authorization).
    /**

    ListenableFuture<Status> checkAuthorization(MethodDescriptor<?, ?> method) {
      if (authStatus.isOk()) {
    TransportAuthorizationState(

     *     failure to perform the authorization check, not that the access is denied.
import javax.annotation.Nullable;
import io.grpc.internal.GrpcAttributes;
   */
      serviceAuthorization = new ConcurrentHashMap<>(8);
              @Override
 * distributed under the License is distributed on an "AS IS" BASIS,

      if (useCache) {

      if (!authStatusFuture.isDone()) {
  }
      return listener;
              @Override
        return newServerCallListenerForPendingAuthResult(

      if (useCache) {


              if (!authStatus.isOk()) {
      // Under high load, this may trigger a large number of concurrent authorization checks that
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.SecurityLevel;
                call.close(authStatus, new Metadata());

          return authorization;

 * Licensed under the Apache License, Version 2.0 (the "License");
      // Only cache decisions if the method can be sampled for tracing,
      return authorization;
                  new Metadata());
        }
      String serviceName = method.getServiceName();
     * @return a future with the result of the authorization check. A failed future represents a
    }
public final class BinderTransportSecurity {
import com.google.common.util.concurrent.FutureCallback;
        .set(
      int remoteUid,
     *
     *

            authorization,
            TRANSPORT_AUTHORIZATION_STATE,

import java.util.concurrent.ExecutionException;
            new FutureCallback<Status>() {
        // Failed futures are treated as an internal error rather than a security rejection.
import io.grpc.Metadata;
        if (authorization != null) {
   *
      // created methods could cause this cache to grow unbounded.
 *
  private BinderTransportSecurity() {}
      // which is true for all generated methods. Otherwise, programmatically
 */
      PendingAuthListener<ReqT, RespT> listener = new PendingAuthListener<>();
            MoreExecutors.directExecutor());
      } else {
  private static final class TransportAuthorizationState {
import io.grpc.Internal;
      //  (uid, serviceName) pair at any given time.
      this.executor = executor;
              public void onSuccess(Status result) {}

  public static void installAuthInterceptor(ServerBuilder<?> serverBuilder) {
      }

   */
  @Internal
  /**
        ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {

    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
 *
      Attributes.Key.create("internal:transport-authorization-state");

   * Intercepts server calls and ensures they're authorized before allowing them to proceed.
/*
          executor);
      ListenableFuture<Status> authStatusFuture =
        int uid, ServerPolicyChecker serverPolicyChecker, Executor executor) {
import io.grpc.Attributes;
}
   * @see io.grpc.binder.SecurityPolicy
      } catch (ExecutionException | CancellationException e) {
  public interface ServerPolicyChecker {

     */
   * @param serverBuilder The ServerBuilder being used to create the server.
      }
      // and asynchronous code if the authorization result is already present.
              call.close(
     */
import io.grpc.MethodDescriptor;
  private static final class ServerAuthInterceptor implements ServerInterceptor {
      // Most SecurityPolicy will have synchronous implementations that provide an
import io.grpc.ServerInterceptor;
   * Maintains the authorization state for a single transport instance. This class lives for the
     * @param serviceName The name of the gRPC service being called.
        serviceAuthorization.putIfAbsent(serviceName, authorization);
                  Status.INTERNAL.withCause(t).withDescription("Authorization future failed"),
        authStatus = Futures.getDone(authStatusFuture);
              listener.startCall(call, headers, next);
    }
  public static void attachAuthAttrs(
    ListenableFuture<Status> checkAuthorizationForServiceAsync(int uid, String serviceName);
 *     http://www.apache.org/licenses/LICENSE-2.0
   */

          authStatusFuture,
      ServerPolicyChecker serverPolicyChecker,
   * Authentication state is fetched from the call attributes, inherited from the transport.
  /**
import io.grpc.ServerCallHandler;
      // TODO(10669): evaluate if there should be at most a single pending authorization check per
      // immediately-resolved Future. In that case, short-circuit to avoid unnecessary allocations
  private static final Attributes.Key<TransportAuthorizationState> TRANSPORT_AUTHORIZATION_STATE =
        authStatus = Status.INTERNAL.withCause(e);
        @Nullable ListenableFuture<Status> authorization = serviceAuthorization.get(serviceName);
        @Nullable String message = e.getMessage();
   * @param executor used for calling into the application. Must outlive the transport.
        }
          authStatus = authStatus.withDescription(message);
     * @param executor used for calling into the application. Must outlive the transport.
   */
import java.util.concurrent.CancellationException;

 * Manages security for an Android Service hosted gRPC server.
          serverPolicyChecker.checkAuthorizationForServiceAsync(uid, serviceName);

 * which ensures calls are authorized before allowing them to proceed.
          transportAuthState.checkAuthorization(call.getMethodDescriptor());
   * <p>This class provides the asynchronous version of {@link io.grpc.binder.SecurityPolicy},
    }
package io.grpc.binder.internal;
            }
   * without necessarily blocking the calling thread.
/**
            public void onFailure(Throwable t) {
   *
            new TransportAuthorizationState(remoteUid, serverPolicyChecker, executor))
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 * limitations under the License.
      try {
    private final int uid;
    private final ConcurrentHashMap<String, ListenableFuture<Status>> serviceAuthorization;
      // fixed-size nature of the thread pool this method runs under.
      boolean useCache = method.isSampledToLocalTracing();
      // perform essentially the same work and have the potential of exhausting the resources they
    @CheckReturnValue
            @Override
   * @param serverPolicyChecker The policy checker for this transport.
  }
 * See the License for the specific language governing permissions and
              public void onFailure(Throwable t) {
          // Authorization check exists and is a pending or successful future (even if for a
    builder
