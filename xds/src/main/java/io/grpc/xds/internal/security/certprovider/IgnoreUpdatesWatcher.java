
 * See the License for the specific language governing permissions and
      delegate.updateSpiffeTrustMap(spiffeTrustMap);
    if (ignoreRootCertUpdates) {
  }
      delegate.updateCertificate(key, certChain);
      CertificateProvider.Watcher delegate, boolean ignoreRootCertUpdates) {
    return delegate;
import io.grpc.Status;
  public void onError(Status errorStatus) {
 *
 * Unless required by applicable law or agreed to in writing, software
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
import com.google.common.annotations.VisibleForTesting;
}
    }
  }
package io.grpc.xds.internal.security.certprovider;
  @Override


import java.util.Map;
    this.delegate = requireNonNull(delegate, "delegate");
 */
  }
 *
import static java.util.Objects.requireNonNull;
import java.security.PrivateKey;
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
  @Override
    }
  public void updateCertificate(PrivateKey key, List<X509Certificate> certChain) {
  private final CertificateProvider.Watcher delegate;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * limitations under the License.

    this.ignoreRootCertUpdates = ignoreRootCertUpdates;



  }
  public void updateTrustedRoots(List<X509Certificate> trustedRoots) {
import java.util.List;
  public CertificateProvider.Watcher getDelegate() {
  public void updateSpiffeTrustMap(Map<String, List<X509Certificate>> spiffeTrustMap) {
 * Copyright 2025 The gRPC Authors
 * you may not use this file except in compliance with the License.
  @Override



      delegate.updateTrustedRoots(trustedRoots);
    delegate.onError(errorStatus);
 * Licensed under the Apache License, Version 2.0 (the "License");
/*
  @Override
 * You may obtain a copy of the License at
  private final boolean ignoreRootCertUpdates;
public final class IgnoreUpdatesWatcher implements CertificateProvider.Watcher {
    if (!ignoreRootCertUpdates) {
  public IgnoreUpdatesWatcher(
    if (!ignoreRootCertUpdates) {
  @VisibleForTesting
    }
import java.security.cert.X509Certificate;
 *
