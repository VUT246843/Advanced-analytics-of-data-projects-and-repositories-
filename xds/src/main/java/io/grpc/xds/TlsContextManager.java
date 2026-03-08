}
public interface TlsContextManager {
 *     http://www.apache.org/licenses/LICENSE-2.0
  /** Creates a SslContextProvider. Used for retrieving a client-side SslContext. */
  SslContextProvider releaseServerSslContextProvider(SslContextProvider sslContextProvider);
   * <p>The instance must have been obtained from {@link #findOrCreateClientSslContextProvider}.
 * Licensed under the Apache License, Version 2.0 (the "License");

   * Releases an instance of the given client-side {@link SslContextProvider}.
   */
   */
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
  /**
   * <p>Caller must not release a reference more than once. It's advised that you clear the
      DownstreamTlsContext downstreamTlsContext);
import io.grpc.Internal;
 */
  SslContextProvider findOrCreateServerSslContextProvider(
  SslContextProvider releaseClientSslContextProvider(SslContextProvider sslContextProvider);
   * reference to the instance with the null returned by this method.

import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
 * You may obtain a copy of the License at
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Copyright 2020 The gRPC Authors
 *
  SslContextProvider findOrCreateClientSslContextProvider(

  /**
   *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /** Creates a SslContextProvider. Used for retrieving a server-side SslContext. */

   * reference to the instance with the null returned by this method.
   *
   * Otherwise will throw IllegalArgumentException.
@Internal
   *
   * <p>Caller must not release a reference more than once. It's advised that you clear the

   * Otherwise will throw IllegalArgumentException.
 * you may not use this file except in compliance with the License.
   * <p>The instance must have been obtained from {@link #findOrCreateServerSslContextProvider}.
   *
 * limitations under the License.
import io.grpc.xds.internal.security.SslContextProvider;
 *

package io.grpc.xds;
   * Releases an instance of the given server-side {@link SslContextProvider}.
/*

 * See the License for the specific language governing permissions and
      UpstreamTlsContext upstreamTlsContext);
 *
