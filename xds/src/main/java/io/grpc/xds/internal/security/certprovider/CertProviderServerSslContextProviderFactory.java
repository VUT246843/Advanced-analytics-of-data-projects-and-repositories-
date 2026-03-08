
   * Creates a {@link CertProviderServerSslContextProvider}.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static com.google.common.base.Preconditions.checkNotNull;

  private static final CertProviderServerSslContextProviderFactory DEFAULT_INSTANCE =
  private final CertificateProviderStore certificateProviderStore;
        node,
        = CertProviderSslContextProvider.getRootCertProviderInstance(commonTlsContext);
 * distributed under the License is distributed on an "AS IS" BASIS,
/**
  public SslContextProvider getProvider(
      Node node,
 *     http://www.apache.org/licenses/LICENSE-2.0
    checkNotNull(downstreamTlsContext, "downstreamTlsContext");
import javax.annotation.Nullable;
    return DEFAULT_INSTANCE;
 * Copyright 2022 The gRPC Authors
}
 * See the License for the specific language governing permissions and
      DownstreamTlsContext downstreamTlsContext,
  public CertProviderServerSslContextProviderFactory(
import io.grpc.xds.client.Bootstrapper.CertificateProviderInfo;
    CommonTlsContext.CertificateProviderInstance rootCertInstance
import io.envoyproxy.envoy.config.core.v3.Node;
  /**
  @VisibleForTesting
      @Nullable Map<String, CertificateProviderInfo> certProviders) {
        certificateProviderStore);
import io.grpc.Internal;

        rootCertInstance,
 *
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
  }
 *
   */
 */
public final class CertProviderServerSslContextProviderFactory {
        downstreamTlsContext,
    CertificateValidationContext staticCertValidationContext

 */

 * Creates CertProviderServerSslContextProvider.
 * you may not use this file except in compliance with the License.
        staticCertValidationContext,
        = CertProviderSslContextProvider.getCertProviderInstance(commonTlsContext);
 * Licensed under the Apache License, Version 2.0 (the "License");

    CommonTlsContext commonTlsContext = downstreamTlsContext.getCommonTlsContext();
        = CertProviderSslContextProvider.getStaticValidationContext(commonTlsContext);
 * You may obtain a copy of the License at

    CommonTlsContext.CertificateProviderInstance certInstance
import com.google.common.annotations.VisibleForTesting;
  }
 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.
    this.certificateProviderStore = certificateProviderStore;
      CertificateProviderStore certificateProviderStore) {
    return new CertProviderServerSslContextProvider(
      new CertProviderServerSslContextProviderFactory(CertificateProviderStore.getInstance());
import java.util.Map;
  public static CertProviderServerSslContextProviderFactory getInstance() {
        certInstance,
        certProviders,
/*
@Internal
package io.grpc.xds.internal.security.certprovider;
import io.grpc.xds.internal.security.SslContextProvider;

import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
 *
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
  }
