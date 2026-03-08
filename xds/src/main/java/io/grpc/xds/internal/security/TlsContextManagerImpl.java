
    CommonTlsContext.Builder builder = downstreamTlsContext.getCommonTlsContext().toBuilder();
    downstreamTlsContext =
 * ReferenceCountingMap}.
  private final ReferenceCountingMap<UpstreamTlsContext, SslContextProvider> mapForClients;
    return mapForServers.release(serverSslContextProvider.getDownstreamTlsContext(),
  }
    mapForClients = new ReferenceCountingMap<>(clientFactory);
  @VisibleForTesting
    this(
  @Override
    checkNotNull(downstreamTlsContext, "downstreamTlsContext");
/*

  }
  }

  TlsContextManagerImpl(
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  public SslContextProvider findOrCreateServerSslContextProvider(
 *
    return mapForServers.get(downstreamTlsContext);
            builder.build(), downstreamTlsContext.isRequireClientCertificate());
 * you may not use this file except in compliance with the License.
      ValueFactory<DownstreamTlsContext, SslContextProvider> serverFactory) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    return mapForClients.release(clientSslContextProvider.getUpstreamTlsContext(),
      SslContextProvider clientSslContextProvider) {
/**
  private final ReferenceCountingMap<DownstreamTlsContext, SslContextProvider> mapForServers;

   * Create a TlsContextManagerImpl instance using the passed in {@link BootstrapInfo}.
import io.grpc.xds.internal.security.ReferenceCountingMap.ValueFactory;
 */
 *

 * distributed under the License is distributed on an "AS IS" BASIS,
  public SslContextProvider releaseServerSslContextProvider(
    checkNotNull(upstreamTlsContext, "upstreamTlsContext");
 * Class to manage {@link SslContextProvider} objects created from inputs we get from xDS. Used by

      ValueFactory<UpstreamTlsContext, SslContextProvider> clientFactory,
    checkNotNull(clientSslContextProvider, "clientSslContextProvider");
        new ClientSslContextProviderFactory(bootstrapInfo),
      DownstreamTlsContext downstreamTlsContext) {
  @VisibleForTesting public TlsContextManagerImpl(BootstrapInfo bootstrapInfo) {
import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
 * {@link SslContextProvider} objects as shared resources via ref-counting as described in {@link
      SslContextProvider serverSslContextProvider) {
 * gRPC-xds to access the SslContext's and is not public API. This manager manages the life-cycle of
  @Override
 * See the License for the specific language governing permissions and
        new ServerSslContextProviderFactory(bootstrapInfo));
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;

        new DownstreamTlsContext(
  }
    return mapForClients.get(upstreamTlsContext);
import io.grpc.xds.TlsContextManager;
}
 */
  /**
 * Copyright 2019 The gRPC Authors

 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.
public final class TlsContextManagerImpl implements TlsContextManager {
      UpstreamTlsContext upstreamTlsContext) {
    checkNotNull(clientFactory, "clientFactory");
    checkNotNull(serverSslContextProvider, "serverSslContextProvider");
import static com.google.common.base.Preconditions.checkNotNull;
  }
import com.google.common.annotations.VisibleForTesting;
        serverSslContextProvider);
  @Override
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
  public SslContextProvider findOrCreateClientSslContextProvider(
   */
 *
  }
    mapForServers = new ReferenceCountingMap<>(serverFactory);
  @Override
  public SslContextProvider releaseClientSslContextProvider(
        clientSslContextProvider);
package io.grpc.xds.internal.security;


    checkNotNull(serverFactory, "serverFactory");
 * You may obtain a copy of the License at
