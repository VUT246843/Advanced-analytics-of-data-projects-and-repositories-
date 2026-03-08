 * Licensed under the Apache License, Version 2.0 (the "License");
      return commonTlsContext.getValidationContext().hasSystemRootCerts();
        .hasCaCertificateProviderInstance()) {
 * Unless required by applicable law or agreed to in writing, software
      return hasDeprecatedField;

    if (commonTlsContext.hasCombinedValidationContext()) {
      return false;
 * you may not use this file except in compliance with the License.
  public static CommonTlsContext.CertificateProviderInstance convert(
        .setCertificateName(pluginInstance.getCertificateName()).build();
        .setInstanceName(pluginInstance.getInstanceName())
    }
          .hasSystemRootCerts();
    return false;
 * You may obtain a copy of the License at
      if (combined.hasDefaultValidationContext()
    if (commonTlsContext.hasCombinedValidationContext()) {
        || hasValidationProviderInstance(commonTlsContext);
}
  }
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateProviderPluginInstance;
package io.grpc.xds.internal.security;
  }
  public static boolean hasCertProviderInstance(CommonTlsContext commonTlsContext) {
   * {@link CommonTlsContext.CertificateProviderInstance}.
      CertificateProviderPluginInstance pluginInstance) {
    if (commonTlsContext.hasValidationContext() && commonTlsContext.getValidationContext()
      return commonTlsContext.getCombinedValidationContext().getDefaultValidationContext()
    }

    }
 * limitations under the License.
   * Converts {@link CertificateProviderPluginInstance} to
          commonTlsContext.getCombinedValidationContext();
   */
 * Copyright 2019 The gRPC Authors
 *
    boolean hasDeprecatedField = commonTlsContext.hasTlsCertificateCertificateProviderInstance();
public final class CommonTlsContextUtil {
  private CommonTlsContextUtil() {}
  }
  }
        return true;
        || hasDeprecatedField
      CommonTlsContext.CombinedCertificateValidationContext combined =
 *

    return CommonTlsContext.CertificateProviderInstance.newBuilder()
      @SuppressWarnings("deprecation")
  private static boolean hasValidationProviderInstance(CommonTlsContext commonTlsContext) {
      }
    if (commonTlsContext.hasValidationContext()) {
    }
 * See the License for the specific language governing permissions and

    return false;

      boolean hasDeprecatedField = combined.hasValidationContextCertificateProviderInstance();
  /**
  public static boolean isUsingSystemRootCerts(CommonTlsContext commonTlsContext) {

    @SuppressWarnings("deprecation")
 * distributed under the License is distributed on an "AS IS" BASIS,
      // Check deprecated field (field 4) in CombinedValidationContext
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
    return commonTlsContext.hasTlsCertificateProviderInstance()
    if (commonTlsContext == null) {
 *
          && combined.getDefaultValidationContext().hasCaCertificateProviderInstance()) {
    }
/*
/** Class for utility functions for {@link CommonTlsContext}. */

 */
      return true;

