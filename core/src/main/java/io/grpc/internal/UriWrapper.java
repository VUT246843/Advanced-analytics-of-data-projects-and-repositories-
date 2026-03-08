  @Nullable
      return uri.toString();

    @Override
 * You may obtain a copy of the License at

    }
  }
      if (!(other instanceof IoGrpcUriWrapper)) {
        return false;
  static UriWrapper wrap(URI uri) {

    return new IoGrpcUriWrapper(uri);
    }
    public boolean equals(Object other) {
      return uri.getAuthority();
    private final URI uri;
  }

      this.uri = checkNotNull(uri);
    }

    public int hashCode() {
 * Licensed under the Apache License, Version 2.0 (the "License");
    @Override
    return new JavaNetUriWrapper(uri);
    @Override
  NameResolver newNameResolver(NameResolver.Factory factory, NameResolver.Args args);
        return true;
 * Copyright 2025 The gRPC Authors
    @Override
    private IoGrpcUriWrapper(Uri uri) {
      this.uri = checkNotNull(uri);
    public int hashCode() {
  }
    }
 * you may not use this file except in compliance with the License.
      return uri.equals(((JavaNetUriWrapper) other).uri);
import io.grpc.Uri;

package io.grpc.internal;
  }
 * Unless required by applicable law or agreed to in writing, software

      if (other == this) {
    private JavaNetUriWrapper(URI uri) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }

    @Override
    }
  /**
      }
    }
    public boolean equals(Object other) {
 *
        return false;
    public String getAuthority() {
  final class JavaNetUriWrapper implements UriWrapper {
      return uri.hashCode();
    public String getScheme() {
  /** Uses the given factory and args to create a {@link NameResolver} for this URI. */
    public NameResolver newNameResolver(NameResolver.Factory factory, NameResolver.Args args) {
    public String toString() {
    }
      return factory.newNameResolver(uri, args);
    @Override

        return true;
   */
    public String getScheme() {
      return uri.getAuthority();
    }

 * See the License for the specific language governing permissions and
    private final Uri uri;
/** Temporary wrapper for a URI-like object to ease the migration to io.grpc.Uri. */
import io.grpc.NameResolver;

 */

 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
      }
    @Override
}
    public NameResolver newNameResolver(NameResolver.Factory factory, NameResolver.Args args) {
      if (other == this) {
    @Override
      return uri.getScheme();
      return uri.getScheme();

    }
      return factory.newNameResolver(uri, args);
    @Override
      }



interface UriWrapper {
  /** Wraps an instance of io.grpc.Uri. */
  /** Wraps an instance of java.net.URI. */


      return uri.equals(((IoGrpcUriWrapper) other).uri);
  static UriWrapper wrap(Uri uri) {
  final class IoGrpcUriWrapper implements UriWrapper {
      if (!(other instanceof JavaNetUriWrapper)) {
      return uri.hashCode();

  String getScheme();
   * not present.

    public String getAuthority() {
      }
import static com.google.common.base.Preconditions.checkNotNull;
/*
      return uri.toString();

   * Returns the authority component of this URI, e.g. "google.com", "127.0.0.1:8080", or null if
    }
    }
 *
  String getAuthority();

    @Override
 *
    @Override

    public String toString() {
import javax.annotation.Nullable;

    }
    }

 * limitations under the License.
    @Override
import java.net.URI;
  /** Returns the scheme component of this URI, e.g. "http", "mailto" or "dns". */
