      throw Status.UNAUTHENTICATED.withDescription("Unable to construct service URI for auth")
/**
import io.grpc.MethodDescriptor;
      Credentials credentials, @SuppressWarnings("unused") Executor executor) {
 * you may not use this file except in compliance with the License.
  }
    }
      for (String key : metadata.keySet()) {
import com.google.auth.Credentials;
    };
import com.google.common.base.Preconditions;

   * for a service to know that the JWT was intended for it. The URI will commonly be verified with
        Metadata.Key<String> headerKey = Metadata.Key.of(key, Metadata.ASCII_STRING_MARSHALLER);
    if (uri.getPort() == defaultPort) {
    } catch (URISyntaxException e) {
    } catch (IOException e) {
          // metadata map until the next refresh cycle. This will be fixed once

      throw Status.UNAUTHENTICATED.withDescription(
    return uri;
import io.grpc.Status;
        delegate().start(responseListener, headers);
/*
          headers.put(headerKey, value);
   * a simple string equality check.
  private static final Metadata toHeaders(Map<String, List<String>> metadata) {
      protected void checkedStart(Listener<RespT> responseListener, Metadata headers)
          // https://github.com/google/google-auth-library-java/issues/3
    // TODO(ejona86): If the call fails for Auth reasons, this does not properly propagate info that
  }
    }
        for (String value : metadata.get(key)) {
          // return value based on the URI.
    return new CheckedForwardingClientCall<ReqT, RespT>(next.newCall(method, callOptions)) {
  }
  }
    }
  /**
    try {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * <p>Uses the new and simplified Google auth library:
            lastMetadata = latestMetadata;
public final class ClientAuthInterceptor implements ClientInterceptor {
  private Metadata cached;
import io.grpc.Channel;
      return credentials.getRequestMetadata(uri);

}
 */
    return headers;
          .withCause(e).asException();
          .withCause(e).asException();
        }


    this.credentials = Preconditions.checkNotNull(credentials, "credentials");
@Deprecated
 * Client interceptor that authenticates all calls by binding header data provided by a credential.
        Metadata cachedSaved;
import io.grpc.ClientInterceptors.CheckedForwardingClientCall;
    // The default port must not be present. Alternative ports should be present.
    Metadata headers = new Metadata();
          cachedSaved = cached;
import java.net.URI;
    }
      }
          uri.getPath(), uri.getQuery(), uri.getFragment());
  private Map<String, List<String>> getRequestMetadata(URI uri) throws StatusException {
            cached = toHeaders(lastMetadata);
import io.grpc.CallOptions;
 *
          // JWT. However, today it does not cache JWT and so we won't bother tring to cache its

      throw Status.UNAUTHENTICATED.withDescription("Channel has no authority").asException();
    final int defaultPort = 443;
package io.grpc.auth;
   */
import io.grpc.Metadata;

 *
    final String scheme = "https";
    String authority = channel.authority();
      return new URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), -1 /* port */,
  private URI serviceUri(Channel channel, MethodDescriptor<?, ?> method) throws StatusException {
 *
          // TODO(louiscryan): This is icky but the current auth library stores the same
            "Unable to construct service URI after removing port")
    if (authority == null) {
    String path = "/" + method.getServiceName();
import java.util.Map;

          throws StatusException {
  }
 * You may obtain a copy of the License at
          .asException();
import java.util.List;
    if (metadata != null) {
 * Licensed under the Apache License, Version 2.0 (the "License");

    // would be in WWW-Authenticate, because it does not yet have access to the header.
  private URI removePort(URI uri) throws StatusException {
        synchronized (ClientAuthInterceptor.this) {
      final MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, final Channel next) {
      }
    } catch (URISyntaxException e) {
import io.grpc.ClientInterceptor;
    URI uri;
      throw Status.UNAUTHENTICATED.withDescription("Unable to get request metadata").withCause(e)
          if (lastMetadata == null || lastMetadata != latestMetadata) {
          // getRequestMetadata() may return a different map based on the provided URI, i.e., for
 * See the License for the specific language governing permissions and
 *
 * https://github.com/google/google-auth-library-java
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.io.IOException;
    }
      uri = new URI(scheme, authority, path, null, null);
    try {
 * @deprecated use {@link MoreCallCredentials#from(Credentials)} instead.
  public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
        headers.merge(cachedSaved);
import io.grpc.ClientCall;
          Map<String, List<String>> latestMetadata = getRequestMetadata(uri);
    }
        URI uri = serviceUri(next, method);
      @Override
 * limitations under the License.
          // is resolved.
  private Map<String, List<String>> lastMetadata;
    try {
  private final Credentials credentials;
import java.net.URISyntaxException;

    // TODO(louiscryan): refresh token asynchronously with this executor.
import io.grpc.StatusException;
        }
 * Typically this will populate the Authorization header but other headers may also be filled out.
 */
  public ClientAuthInterceptor(
      uri = removePort(uri);
import java.util.concurrent.Executor;
   * Generate a JWT-specific service URI. The URI is simply an identifier with enough information
 *
    // Always use HTTPS, by definition.
  }
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
          }
  @Override
 * Copyright 2014 The gRPC Authors
