      CertificateProviderStore certificateProviderStore) {

          CertificateValidationContext certificateValidationContext)
 * distributed under the License is distributed on an "AS IS" BASIS,
          certificateValidationContext,
}
        rootCertInstance,
      getSslContextBuilderAndTrustManager(
    if (savedSpiffeTrustMap != null) {
      trustManagerFactory = new XdsTrustManagerFactory(
 *
    } else {
  }
  }
 * You may obtain a copy of the License at
      CertificateValidationContext staticCertValidationContext,

        certProviders,
      @Nullable Map<String, CertificateProviderInfo> certProviders,
                  ? false : ((UpstreamTlsContext) tlsContext).getAutoSniSanValidation()));
      CommonTlsContext.CertificateProviderInstance certInstance,
    SslContextBuilder sslContextBuilder = GrpcSslContexts.forClient();
 *
import java.util.AbstractMap;
      sslContextBuilder = sslContextBuilder.trustManager(
import io.envoyproxy.envoy.config.core.v3.Node;
      Node node,
 * limitations under the License.
            Arrays.asList(trustManagerFactory.getTrustManagers())));
    super(

              savedTrustedRoots.toArray(new X509Certificate[0]),
          savedTrustedRoots.toArray(new X509Certificate[0]),
 */
      throw new IllegalStateException("There must be trusted roots or a SPIFFE trust map");
      UpstreamTlsContext upstreamTlsContext,
        staticCertValidationContext,
      sslContextBuilder.keyManager(savedKey, savedCertChain);
import java.util.Map;
    }
import java.security.cert.CertStoreException;
        certificateProviderStore);
import javax.net.ssl.X509TrustManager;
        io.grpc.internal.CertificateUtils.getX509ExtendedTrustManager(
    } else if (savedTrustedRoots != null) {
                ? false : ((UpstreamTlsContext) tlsContext).getAutoSniSanValidation()));
 * Copyright 2020 The gRPC Authors
        node,
      sslContextBuilder = sslContextBuilder.trustManager(trustManagerFactory);
final class CertProviderClientSslContextProvider extends CertProviderSslContextProvider {
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
  protected final AbstractMap.SimpleImmutableEntry<SslContextBuilder, X509TrustManager>
            autoSniSanValidationDoesNotApply
import io.grpc.xds.client.Bootstrapper.CertificateProviderInfo;
import io.netty.handler.ssl.SslContextBuilder;
import javax.annotation.Nullable;
          ((UpstreamTlsContext) tlsContext).getAutoSniSanValidation());
 *     http://www.apache.org/licenses/LICENSE-2.0
            savedSpiffeTrustMap,
      sslContextBuilder = sslContextBuilder.trustManager(trustManagerFactory);
        certInstance,
    } else {
 *
    }
      CommonTlsContext.CertificateProviderInstance rootCertInstance,
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
    if (isMtls()) {
        new XdsTrustManagerFactory(
          new XdsTrustManagerFactory(
      trustManagerFactory = new XdsTrustManagerFactory(
/*
 * See the License for the specific language governing permissions and
            certificateValidationContext,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override

              throws CertStoreException {
              certificateValidationContext,

import io.grpc.xds.internal.security.trust.XdsTrustManagerFactory;
/** A client SslContext provider using CertificateProviderInstance to fetch secrets. */
          savedSpiffeTrustMap,
          certificateValidationContext,
          ((UpstreamTlsContext) tlsContext).getAutoSniSanValidation());
 * you may not use this file except in compliance with the License.
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
 * Unless required by applicable law or agreed to in writing, software
    return new AbstractMap.SimpleImmutableEntry<>(sslContextBuilder,
      sslContextBuilder = sslContextBuilder.trustManager(
import java.util.Arrays;
        upstreamTlsContext,
package io.grpc.xds.internal.security.certprovider;
      // Should be impossible because of the check in CertProviderClientSslContextProviderFactory
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
    if (savedSpiffeTrustMap != null) {
  CertProviderClientSslContextProvider(
              autoSniSanValidationDoesNotApply
import io.grpc.netty.GrpcSslContexts;
    XdsTrustManagerFactory trustManagerFactory;
import java.security.cert.X509Certificate;
