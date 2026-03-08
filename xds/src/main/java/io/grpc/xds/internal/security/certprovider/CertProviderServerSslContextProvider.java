  CertProviderServerSslContextProvider(
import java.security.cert.CertificateException;
      CertificateProviderStore certificateProviderStore) {
        checkNotNull(certInstance, "Server SSL requires certInstance"),
 * Copyright 2020 The gRPC Authors
import javax.annotation.Nullable;
  }
import io.envoyproxy.envoy.config.core.v3.Node;
    // TrustManager in the below return value is not used on the server side, so setting it to null
  @Override
    SslContextBuilder sslContextBuilder = SslContextBuilder.forServer(savedKey, savedCertChain);
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
        certProviders,
        rootCertInstance,
      trustManagerFactory = new XdsTrustManagerFactory(
    sslContextBuilder = GrpcSslContexts.configure(sslContextBuilder);
/** A server SslContext provider using CertificateProviderInstance to fetch secrets. */
    }
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
 * limitations under the License.
      CommonTlsContext.CertificateProviderInstance rootCertInstance,
    } else if (isMtls()) {

 * distributed under the License is distributed on an "AS IS" BASIS,
          certificateValidationContextdationContext, false);

        staticCertValidationContext,
 */

import io.netty.handler.ssl.SslContextBuilder;
          certificateValidationContextdationContext, false);
    if (isMtls() && savedSpiffeTrustMap != null) {

 * You may obtain a copy of the License at

 *     http://www.apache.org/licenses/LICENSE-2.0
        certificateProviderStore);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    XdsTrustManagerFactory trustManagerFactory = null;
          throws CertStoreException, CertificateException, IOException {
    super(
}
      @Nullable Map<String, CertificateProviderInfo> certProviders,
import javax.net.ssl.X509TrustManager;
import io.grpc.xds.client.Bootstrapper.CertificateProviderInfo;
 *
 *
final class CertProviderServerSslContextProvider extends CertProviderSslContextProvider {
      Node node,
import io.grpc.xds.internal.security.trust.XdsTrustManagerFactory;
          savedTrustedRoots.toArray(new X509Certificate[0]),
import io.grpc.netty.GrpcSslContexts;
        downstreamTlsContext,
import java.security.cert.X509Certificate;

import java.util.AbstractMap;

import java.security.cert.CertStoreException;
import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
 * Licensed under the Apache License, Version 2.0 (the "License");
      CommonTlsContext.CertificateProviderInstance certInstance,
    setClientAuthValues(sslContextBuilder, trustManagerFactory);
import static com.google.common.base.Preconditions.checkNotNull;
        node,
      trustManagerFactory = new XdsTrustManagerFactory(
      DownstreamTlsContext downstreamTlsContext,
 * Unless required by applicable law or agreed to in writing, software
 *
import java.io.IOException;
 * See the License for the specific language governing permissions and
    return new AbstractMap.SimpleImmutableEntry<>(sslContextBuilder, null);
      getSslContextBuilderAndTrustManager(
  protected final AbstractMap.SimpleImmutableEntry<SslContextBuilder, X509TrustManager>
package io.grpc.xds.internal.security.certprovider;
/*
          savedSpiffeTrustMap,
 * you may not use this file except in compliance with the License.
  }
import java.util.Map;
          CertificateValidationContext certificateValidationContextdationContext)
      CertificateValidationContext staticCertValidationContext,
