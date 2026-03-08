    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      DownstreamTlsContext downstreamTlsContext) {
      BootstrapInfo bootstrapInfo, CertProviderServerSslContextProviderFactory factory) {
    checkNotNull(downstreamTlsContext, "downstreamTlsContext");
import static com.google.common.base.Preconditions.checkNotNull;
    checkNotNull(
  }
          bootstrapInfo.node().toEnvoyProtoNode(),
  }
 * You may obtain a copy of the License at
          downstreamTlsContext,
 *     http://www.apache.org/licenses/LICENSE-2.0

 * See the License for the specific language governing permissions and
      return certProviderServerSslContextProviderFactory.getProvider(
import io.grpc.xds.internal.security.certprovider.CertProviderServerSslContextProviderFactory;
package io.grpc.xds.internal.security;
 *

  ServerSslContextProviderFactory(BootstrapInfo bootstrapInfo) {
    throw new UnsupportedOperationException("Unsupported configurations in DownstreamTlsContext!");
          bootstrapInfo.certProviders());

 * Unless required by applicable law or agreed to in writing, software
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
 * Copyright 2019 The gRPC Authors
 *
    if (CommonTlsContextUtil.hasCertProviderInstance(
    implements ValueFactory<DownstreamTlsContext, SslContextProvider> {
  @Override
 *

final class ServerSslContextProviderFactory
        "downstreamTlsContext should have CommonTlsContext");
  /** Creates a SslContextProvider from the given DownstreamTlsContext. */
 * limitations under the License.
        downstreamTlsContext.getCommonTlsContext())) {

    this.certProviderServerSslContextProviderFactory = factory;

      certProviderServerSslContextProviderFactory;
/*
  }
}
    this(bootstrapInfo, CertProviderServerSslContextProviderFactory.getInstance());
import io.grpc.xds.internal.security.ReferenceCountingMap.ValueFactory;

 * you may not use this file except in compliance with the License.
/** Factory to create server-side SslContextProvider from DownstreamTlsContext. */
import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
  private BootstrapInfo bootstrapInfo;
 * distributed under the License is distributed on an "AS IS" BASIS,
  public SslContextProvider create(

import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
    this.bootstrapInfo = bootstrapInfo;
        downstreamTlsContext.getCommonTlsContext(),
  ServerSslContextProviderFactory(
  private final CertProviderServerSslContextProviderFactory
