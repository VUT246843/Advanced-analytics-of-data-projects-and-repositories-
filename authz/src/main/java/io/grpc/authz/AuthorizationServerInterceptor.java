 * Copyright 2022 The gRPC Authors


/**
import java.util.ArrayList;
 * you may not use this file except in compliance with the License.
  // Static method that creates an AuthorizationServerInterceptor.

 * See the License for the specific language governing permissions and
import io.grpc.ExperimentalApi;
 */
 * Authorization server interceptor for static policy. The class will get
import io.grpc.ServerCallHandler;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      throw new IllegalArgumentException("Failed to translate authorization policy");
      throws IOException {
      interceptors.add(
            io.envoyproxy.envoy.extensions.filters.http.rbac.v3.RBAC.newBuilder()
  private final List<ServerInterceptor> interceptors = new ArrayList<>();
import static com.google.common.base.Preconditions.checkNotNull;
 * change the policy after creation, see FileWatcherAuthorizationServerInterceptor.
      next = InternalServerInterceptors.interceptCallHandlerCreate(interceptor, next);

 */
import io.grpc.ServerCall;
import io.envoyproxy.envoy.config.rbac.v3.RBAC;
  public static AuthorizationServerInterceptor create(String authorizationPolicy) 
    List<RBAC> rbacs = AuthorizationPolicyTranslator.translate(authorizationPolicy);

  }
 *
import java.io.IOException;
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
}
      ServerCallHandler<ReqT, RespT> next) {
 * You may obtain a copy of the License at
  private AuthorizationServerInterceptor(String authorizationPolicy) 
import io.grpc.ServerInterceptor;
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
    if (rbacs == null || rbacs.isEmpty() || rbacs.size() > 2) {
    return new AuthorizationServerInterceptor(authorizationPolicy);

public final class AuthorizationServerInterceptor implements ServerInterceptor {
  @Override
 * authorization decisions. The policy cannot be changed once created. To
 * gRPC Authorization policy</a> as a JSON string during initialization.
 * limitations under the License.
 * This policy will be translated to Envoy RBAC policies to make
  }
    checkNotNull(authorizationPolicy, "authorizationPolicy");
import io.grpc.Metadata;
      throws IOException {
            .setRules(rbac).build()));
import io.grpc.InternalServerInterceptors;
    for (ServerInterceptor interceptor: interceptors) {
      ServerCall<ReqT, RespT> call, Metadata headers, 
  public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/9746")
    }
          InternalRbacFilter.createInterceptor(

package io.grpc.authz;
import java.util.List;
    }
    return next.startCall(call, headers);
 * <a href="https://github.com/grpc/proposal/blob/master/A43-grpc-authorization-api.md#user-facing-authorization-policy">
import io.grpc.xds.InternalRbacFilter;
 *
 * Unless required by applicable law or agreed to in writing, software
    for (RBAC rbac: rbacs) {
/*
