  public void start() {
      getWatcher().removeWatcher(watcher);
          .map(X509TrustManager.class::cast)
  }

          .collect(Collectors.toList());
 * An non-registered provider for CertProviderSslContextProvider to use the same code path for

import javax.net.ssl.X509TrustManager;
  @Override
    super(new DistributorWatcher(), false);
import java.util.Arrays;
/**
      getWatcher().onError(Status.UNAVAILABLE
    }

import java.util.List;
import java.security.KeyStore;
      trustManagerFactory.init((KeyStore) null);
    for (Watcher watcher : getWatcher().getDownstreamWatchers()) {

          TrustManagerFactory.getDefaultAlgorithm());
 * you may not use this file except in compliance with the License.
      TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(
    getWatcher().addWatcher(watcher);
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.security.cert.X509Certificate;
    // Unnecessary because there's no more callbacks, but do it for good measure
import java.security.NoSuchAlgorithmException;

import javax.net.ssl.TrustManager;

 *
import java.util.stream.Collectors;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.Collection;
  @Override
 * limitations under the License.
  }
          .withDescription("Could not load system root certs")
final class SystemRootCertificateProvider extends CertificateProvider {
          .flatMap(Collection::stream)
  }
package io.grpc.xds.internal.security.certprovider;
          .withCause(ex));
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
import javax.net.ssl.TrustManagerFactory;
 */
/*
      List<TrustManager> trustManagers = Arrays.asList(trustManagerFactory.getTrustManagers());
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Copyright 2020 The gRPC Authors
    }
import io.grpc.Status;
}
 * See the License for the specific language governing permissions and
import java.security.KeyStoreException;
          .filter(X509TrustManager.class::isInstance)
  public void close() {
  public SystemRootCertificateProvider(CertificateProvider.Watcher watcher) {
    } catch (KeyStoreException | NoSuchAlgorithmException ex) {
 */
      getWatcher().updateTrustedRoots(rootCerts);
 * system root certs as provider-obtained certs.
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 *
      List<X509Certificate> rootCerts = trustManagers.stream()
          .map(trustManager -> Arrays.asList(trustManager.getAcceptedIssuers()))
    try {
