        status = Status.UNAUTHENTICATED.withDescription("Invalid access token authHeaderValue");
  public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> serverCall,
 * authorization server).
 * A real implementation will validate the access token using the resource server (or the
        }
 *
import io.grpc.ServerCall;
 *
              .withValue(Constant.CLIENT_ID_CONTEXT_KEY, tokens[1]);
      status = Status.UNAUTHENTICATED.withDescription("Unknown authorization type");

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      if (!tokenValue.startsWith(Constant.ACCESS_TOKEN)) {
import io.grpc.Metadata;
        if (tokens.length >= 3 && tokens[2].equals(Constant.REFRESH_SUFFIX)) {
 * you may not use this file except in compliance with the License.
 * Copyright 2023 The gRPC Authors
    String authHeaderValue = metadata.get(Constant.AUTHORIZATION_METADATA_KEY);
        } else {
 * You may obtain a copy of the License at
import io.grpc.Status;
 */
    };
}
    if (authHeaderValue == null) {
 * limitations under the License.
/*
      status = Status.UNAUTHENTICATED.withDescription("Authorization token is missing");
  @Override

 *
package io.grpc.examples.oauth;
class OAuth2ServerInterceptor implements ServerInterceptor {
 * See the License for the specific language governing permissions and
    // at this point we have auth failure: skip further processing and close the call

  private static final String BEARER_TYPE = "Bearer";
import io.grpc.ServerCallHandler;
/**
        String[] tokens = tokenValue.split(":");

          return Contexts.interceptCall(ctx, serverCall, metadata, serverCallHandler);
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.Contexts;
 * distributed under the License is distributed on an "AS IS" BASIS,
    Status status = Status.OK;
          status = Status.UNAUTHENTICATED.withDescription("stale credentials");
      // remove authorization type prefix
 * is that the token has been refreshed at least once.

 * identifier obtained from the token into the context. The one check it does on the access token
    return new ServerCall.Listener<ReqT>() {
          // set access tokenValue into current context
import io.grpc.Context;
      // noop
      String tokenValue = authHeaderValue.substring(BEARER_TYPE.length()).trim();

import io.grpc.ServerInterceptor;
          Context ctx = Context.current()
 * Unless required by applicable law or agreed to in writing, software
    } else if (!authHeaderValue.startsWith(BEARER_TYPE)) {
    serverCall.close(status, new Metadata());
      } else {
    } else {
  }
    }
 */
      }
 * This interceptor gets the OAuth2 access token from metadata, verifies it and sets the client
 *

 * Licensed under the Apache License, Version 2.0 (the "License");

      Metadata metadata, ServerCallHandler<ReqT, RespT> serverCallHandler) {
