 */
          metadataApplier.apply(headers);
 * See the License for the specific language governing permissions and
 *
  }
import io.grpc.Metadata;
    });
 */
      final MetadataApplier metadataApplier) {
import io.jsonwebtoken.Jwts;
 *
      public void run() {
 * distributed under the License is distributed on an "AS IS" BASIS,
    final String jwt =

            .setSubject(subject)

 * limitations under the License.
    this.subject = subject;
 *
        try {

            .signWith(SignatureAlgorithm.HS256, Constant.JWT_SIGNING_KEY)
              String.format("%s %s", Constant.BEARER_TYPE, jwt));

 * You may obtain a copy of the License at
        } catch (Throwable e) {
/**
        }
    // Make a JWT compact serialized string.
            .compact();
  private final String subject;
      }
 * server in the request metadata with the "Authorization" key and the "Bearer" prefix.
public class JwtCredential extends CallCredentials {
package io.grpc.examples.jwtauth;
import io.jsonwebtoken.SignatureAlgorithm;
import java.util.concurrent.Executor;
    // This example omits setting the expiration, but a real application should do it.
 * CallCredentials implementation, which carries the JWT value that will be propagated to the
 * you may not use this file except in compliance with the License.
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.Status;

}
import io.grpc.CallCredentials;
    executor.execute(new Runnable() {
          headers.put(Constant.AUTHORIZATION_METADATA_KEY,
  JwtCredential(String subject) {
 * Copyright 2019 The gRPC Authors
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          Metadata headers = new Metadata();
        Jwts.builder()
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
 *     http://www.apache.org/licenses/LICENSE-2.0
          metadataApplier.fail(Status.UNAUTHENTICATED.withCause(e));

      @Override

/*
  public void applyRequestMetadata(final RequestInfo requestInfo, final Executor executor,
