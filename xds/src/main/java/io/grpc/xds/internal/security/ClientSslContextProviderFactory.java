
  }
  ClientSslContextProviderFactory(
  /** Creates an SslContextProvider from the given UpstreamTlsContext. */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/** Factory to create client-side SslContextProvider from UpstreamTlsContext. */

    this(bootstrapInfo, CertProviderClientSslContextProviderFactory.getInstance());
 * you may not use this file except in compliance with the License.
  }
        bootstrapInfo.certProviders());

  public SslContextProvider create(UpstreamTlsContext upstreamTlsContext) {
package io.grpc.xds.internal.security;
  }
    this.certProviderClientSslContextProviderFactory = factory;
 * You may obtain a copy of the License at

 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;

 */
import io.grpc.xds.internal.security.certprovider.CertProviderClientSslContextProviderFactory;
import io.grpc.xds.internal.security.ReferenceCountingMap.ValueFactory;
        bootstrapInfo.node().toEnvoyProtoNode(),
final class ClientSslContextProviderFactory
    implements ValueFactory<UpstreamTlsContext, SslContextProvider> {
  private BootstrapInfo bootstrapInfo;
/*
  private final CertProviderClientSslContextProviderFactory
      BootstrapInfo bootstrapInfo, CertProviderClientSslContextProviderFactory factory) {
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
  ClientSslContextProviderFactory(BootstrapInfo bootstrapInfo) {
 * limitations under the License.
    return certProviderClientSslContextProviderFactory.getProvider(
  @Override

 *
}
    this.bootstrapInfo = bootstrapInfo;
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
 * Unless required by applicable law or agreed to in writing, software
      certProviderClientSslContextProviderFactory;
 *

        upstreamTlsContext,
 * Copyright 2019 The gRPC Authors
