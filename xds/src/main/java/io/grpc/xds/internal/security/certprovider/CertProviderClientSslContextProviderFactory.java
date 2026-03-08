    }
 *
 *

    CommonTlsContext.CertificateProviderInstance certInstance
        = CertProviderSslContextProvider.getCertProviderInstance(commonTlsContext);

import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
 *
import javax.annotation.Nullable;
          staticCertValidationContext,
      Node node,
 * limitations under the License.
import io.grpc.xds.client.Bootstrapper.CertificateProviderInfo;
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.util.Map;
      CertificateProviderStore certificateProviderStore) {
  private final CertificateProviderStore certificateProviderStore;
  public static CertProviderClientSslContextProviderFactory getInstance() {
    CommonTlsContext.CertificateProviderInstance rootCertInstance
 * See the License for the specific language governing permissions and
   */

/**
package io.grpc.xds.internal.security.certprovider;

 */
    this.certificateProviderStore = certificateProviderStore;
import static com.google.common.base.Preconditions.checkNotNull;
  @VisibleForTesting

      UpstreamTlsContext upstreamTlsContext,
  /**

        || CommonTlsContextUtil.isUsingSystemRootCerts(upstreamTlsContext.getCommonTlsContext())) {
    CertificateValidationContext staticCertValidationContext
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
/*
  public SslContextProvider getProvider(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

import io.envoyproxy.envoy.config.core.v3.Node;
  private static final CertProviderClientSslContextProviderFactory DEFAULT_INSTANCE =
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.xds.internal.security.CommonTlsContextUtil;
    return DEFAULT_INSTANCE;
        = CertProviderSslContextProvider.getRootCertProviderInstance(commonTlsContext);
    checkNotNull(upstreamTlsContext, "upstreamTlsContext");
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
}
          certProviders,
 * Copyright 2022 The gRPC Authors
          certificateProviderStore);
    if (CommonTlsContextUtil.hasCertProviderInstance(upstreamTlsContext.getCommonTlsContext())
   * Creates a {@link CertProviderClientSslContextProvider}.
  }
 * Creates CertProviderClientSslContextProvider.
        = CertProviderSslContextProvider.getStaticValidationContext(commonTlsContext);
    throw new UnsupportedOperationException("Unsupported configurations in UpstreamTlsContext!");
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;

      new CertProviderClientSslContextProviderFactory(CertificateProviderStore.getInstance());
          rootCertInstance,
import com.google.common.annotations.VisibleForTesting;
      @Nullable Map<String, CertificateProviderInfo> certProviders) {
          certInstance,
@Internal
  public CertProviderClientSslContextProviderFactory(
      return new CertProviderClientSslContextProvider(
import io.grpc.xds.internal.security.SslContextProvider;
    CommonTlsContext commonTlsContext = upstreamTlsContext.getCommonTlsContext();
import io.grpc.Internal;
          node,
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
public final class CertProviderClientSslContextProviderFactory {
 * Unless required by applicable law or agreed to in writing, software
          upstreamTlsContext,
