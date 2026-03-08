            .withValue(Constant.CLIENT_ID_CONTEXT_KEY, claims.getBody().getSubject());
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.jsonwebtoken.Claims;


    } else if (!value.startsWith(Constant.BEARER_TYPE)) {
 * checks (expiration date, issuer and etc.), it relies only on the signature of the token for

    serverCall.close(status, new Metadata());
      try {

import io.grpc.Context;
 * verification.
import io.jsonwebtoken.JwtParser;
 */
 */
      Jws<Claims> claims = null;
      status = Status.UNAUTHENTICATED.withDescription("Unknown authorization type");
package io.grpc.examples.jwtauth;
/*
 * Copyright 2019 The gRPC Authors
 *
      }

      } catch (JwtException e) {
        Context ctx = Context.current()
  public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> serverCall,
    if (value == null) {
        claims = parser.parseClaimsJws(token);
import io.grpc.Metadata;
import io.grpc.ServerCallHandler;
import io.grpc.Contexts;
/**
import io.grpc.ServerInterceptor;

      String token = value.substring(Constant.BEARER_TYPE.length()).trim();
      // remove authorization type prefix
      if (claims != null) {
 * Unless required by applicable law or agreed to in writing, software
    };
    }

import io.jsonwebtoken.Jwts;
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
}
        status = Status.UNAUTHENTICATED.withDescription(e.getMessage()).withCause(e);
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
    Status status = Status.OK;
        return Contexts.interceptCall(ctx, serverCall, metadata, serverCallHandler);
 * distributed under the License is distributed on an "AS IS" BASIS,
    String value = metadata.get(Constant.AUTHORIZATION_METADATA_KEY);
    } else {
import io.jsonwebtoken.Jws;

 * See the License for the specific language governing permissions and
  }
import io.jsonwebtoken.JwtException;
        // set client id into current context
      status = Status.UNAUTHENTICATED.withDescription("Authorization token is missing");
    return new ServerCall.Listener<ReqT>() {
        // verify token signature and parse claims
      Metadata metadata, ServerCallHandler<ReqT, RespT> serverCallHandler) {
 *
  private JwtParser parser = Jwts.parser().setSigningKey(Constant.JWT_SIGNING_KEY);
 * You may obtain a copy of the License at
      }
public class JwtServerInterceptor implements ServerInterceptor {
 * obtained from the token into the context. In order not to complicate the example with additional
      // noop
import io.grpc.Status;
 * you may not use this file except in compliance with the License.
  @Override
import io.grpc.ServerCall;
 * This interceptor gets the JWT from the metadata, verifies it and sets the client identifier
