  @Override

      rootCertHandle = certProviderInstanceConfig == null ? null
    }

    }
        updateSslContext();
  @Nullable protected List<X509Certificate> savedCertChain;
      return CommonTlsContextUtil.convert(certValidationContext.getCaCertificateProviderInstance());
    return certInstance != null && (rootCertInstance != null || isUsingSystemRootCerts);
 * You may obtain a copy of the License at
  @Override
            ? commonTlsContext.getTlsCertificateCertificateProviderInstance()
}
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext.CertificateProviderInstance;
    if (!isUsingSystemRootCerts) {
import io.grpc.xds.EnvoyServerProtoData.BaseTlsContext;
      // they impossible and should be assertions?
  @Nullable protected final CertificateProviderInstance rootCertInstance;

    }
      if (savedKey != null && (savedTrustedRoots != null || savedSpiffeTrustMap != null)) {
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Nullable
      return CommonTlsContextUtil.convert(commonTlsContext.getTlsCertificateProviderInstance());
    updateSslContextWhenReady();
    savedKey = null;
  }
    }

      }
        && rootCertInstance.getInstanceName().equals(certInstance.getInstanceName());

    } else if (isRegularTlsAndClientSide()) {
      SystemRootCertificateProvider systemRootProvider = new SystemRootCertificateProvider(this);
  }
    } else if (commonTlsContext.hasCombinedValidationContext()) {
import io.grpc.xds.internal.security.DynamicSslContextProvider;
          commonTlsContext.getCombinedValidationContext();
    if (rootCertHandle != null) {
import java.util.List;
    }
      CertificateProviderInfo certProviderInstanceConfig =
      }
        updateSslContext();
            : null;
 *
  interface NoExceptionCloseable extends Closeable {
      return commonTlsContext.getValidationContext();
    this.isUsingSystemRootCerts = rootCertInstance == null
  protected static CommonTlsContext.CertificateProviderInstance getRootCertProviderInstance(
/*
  @Override
  }
    if (certHandle != null) {
    return (rootCertInstance != null || isUsingSystemRootCerts) && certInstance == null;



  }
    boolean createRootCertInstance = rootCertInstance != null && rootCertInstance.isInitialized();
    super(tlsContext, staticCertValidationContext);
 * See the License for the specific language governing permissions and
              false)::close;
    savedKey = key;
    if (createRootCertInstance && !sharedCertInstance) {
              watcher,
        return combinedValidationContext.getDefaultValidationContext();
      CommonTlsContext commonTlsContext) {
    if (createCertInstance) {
  @Nullable private final NoExceptionCloseable rootCertHandle;
  @Nullable protected PrivateKey savedKey;
      certHandle = null;
      CommonTlsContext commonTlsContext) {

    @SuppressWarnings("deprecation")
    return staticCertificateValidationContext;
    return null;
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
      }
    if (commonTlsContext.hasTlsCertificateProviderInstance()) {
  @Nullable private final NoExceptionCloseable certHandle;

  public final void close() {
        clearKeysAndCerts();
  @Override

  }
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.xds.internal.security.certprovider;
 * Copyright 2020 The gRPC Authors
          getCertProviderConfig(certProviders, rootCertInstance.getInstanceName());

              new IgnoreUpdatesWatcher(this, /* ignoreRootCertUpdates= */ false),
    updateSslContextWhenReady();
  private final boolean isUsingSystemRootCerts;
    } else {
  @Nullable protected Map<String, List<X509Certificate>> savedSpiffeTrustMap;
import java.util.Map;
  private void updateSslContextWhenReady() {
          : certificateProviderStore.createOrGetProvider(
    }
      CertificateProvider.Watcher watcher = this;

      // TODO: Previously we'd hang if certProviderInstanceConfig were null or
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
 * Unless required by applicable law or agreed to in writing, software
      BaseTlsContext tlsContext,
          getCertProviderConfig(certProviders, certInstance.getInstanceName());
      rootCertHandle = null;
    // Fall back to deprecated field for backward compatibility with Istio
 *
  }
      certHandle.close();
    } else {
  @Nullable
  private void clearKeysAndCerts() {
abstract class CertProviderSslContextProvider extends DynamicSslContextProvider implements
  }
import io.envoyproxy.envoy.config.core.v3.Node;
    savedCertChain = certChain;
      CertificateValidationContext staticCertValidationContext,
    }
  public final void updateSpiffeTrustMap(Map<String, List<X509Certificate>> spiffeTrustMap) {
      if (!sharedCertInstance && !isUsingSystemRootCerts) {
    CertificateValidationContext certValidationContext = getStaticValidationContext(
              certProviderInstanceConfig.pluginName(),
      rootCertHandle.close();
    boolean sharedCertInstance = createCertInstance && createRootCertInstance
 * limitations under the License.
import java.security.cert.X509Certificate;
    savedSpiffeTrustMap = spiffeTrustMap;
    void close();
import io.grpc.xds.internal.security.CommonTlsContextUtil;
      CommonTlsContext.CombinedCertificateValidationContext combinedValidationContext =
  protected static CertificateProviderInstance getCertProviderInstance(
              rootCertInstance.getCertificateName(),
  protected final boolean isRegularTlsAndClientSide() {
    savedCertChain = null;
        clearKeysAndCerts();

 *     http://www.apache.org/licenses/LICENSE-2.0
    this.rootCertInstance = rootCertInstance;
      rootCertHandle = systemRootProvider::close;
    } else if (isRegularTlsAndServerSide()) {

      CertificateProviderInstance rootCertInstance,
  private static CertificateProviderInfo getCertProviderConfig(
        updateSslContext();
      certHandle = certProviderInstanceConfig == null ? null
    return null;
          : certificateProviderStore.createOrGetProvider(
  protected final boolean isRegularTlsAndServerSide() {
    return certInstance != null && rootCertInstance == null;
    if (commonTlsContext.hasValidationContext()) {

import java.io.Closeable;
  }
  public final void updateCertificate(PrivateKey key, List<X509Certificate> certChain) {
      }
      CertificateProviderStore certificateProviderStore) {
import javax.annotation.Nullable;
              certProviderInstanceConfig.config(),
  @Nullable private final CertificateProviderInstance certInstance;
  @Override
  protected final CertificateValidationContext generateCertificateValidationContext() {
      if (savedTrustedRoots != null || savedSpiffeTrustMap != null) {
 *

/** Base class for {@link CertProviderClientSslContextProvider}. */
 * you may not use this file except in compliance with the License.
      Node node,
  }
  protected static CertificateValidationContext getStaticValidationContext(
 */
  protected final boolean isMtls() {
  }

      CertificateProviderInstance certInstance,
    boolean createCertInstance = certInstance != null && certInstance.isInitialized();
  protected CertProviderSslContextProvider(
  @Nullable protected List<X509Certificate> savedTrustedRoots;
    if (certValidationContext != null && certValidationContext.hasCaCertificateProviderInstance()) {
    this.certInstance = certInstance;
    return deprecatedInstance;
    }
    return certProviders != null ? certProviders.get(pluginInstanceName) : null;
      savedTrustedRoots = null;
import java.security.PrivateKey;
      @Nullable Map<String, CertificateProviderInfo> certProviders,
      CommonTlsContext commonTlsContext) {

      CertificateProviderInfo certProviderInstanceConfig =
        && CommonTlsContextUtil.isUsingSystemRootCerts(tlsContext.getCommonTlsContext());
    CertificateProvider.Watcher {
      if (savedKey != null) {
  }
        watcher = new IgnoreUpdatesWatcher(watcher, /* ignoreRootCertUpdates= */ true);
  }
        commonTlsContext);
              true)::close;
      // certInstance.isInitialized() == false. Now we'll proceed. Those should be errors, or are
      @Nullable Map<String, CertificateProviderInfo> certProviders, String pluginInstanceName) {
  }
              certInstance.getCertificateName(),
      savedSpiffeTrustMap = null;
    @Override
  @Nullable
        commonTlsContext.hasTlsCertificateCertificateProviderInstance()
    savedTrustedRoots = trustedRoots;
    if (isMtls()) {
  }

  }
  public final void updateTrustedRoots(List<X509Certificate> trustedRoots) {
    updateSslContextWhenReady();
    } else if (rootCertInstance == null
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
              certProviderInstanceConfig.pluginName(),
      }
      if (combinedValidationContext.hasDefaultValidationContext()) {
      systemRootProvider.start();
    CertificateProviderInstance deprecatedInstance =
        clearKeysAndCerts();
        && CommonTlsContextUtil.isUsingSystemRootCerts(tlsContext.getCommonTlsContext())) {
  }
              certProviderInstanceConfig.config(),
import io.grpc.xds.client.Bootstrapper.CertificateProviderInfo;
