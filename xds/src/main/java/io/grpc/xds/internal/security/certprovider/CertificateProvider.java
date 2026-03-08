  @VisibleForTesting
    this.watcher = watcher;
import io.grpc.Status;
      checkNotNull(trustedRoots, "trustedRoots");
}

    }
    }
    }
import static com.google.common.base.Preconditions.checkNotNull;
import java.util.List;


 */
/*
/**

import java.security.PrivateKey;
    private void sendLastTrustedRootsUpdate(Watcher watcher) {
  protected CertificateProvider(DistributorWatcher watcher, boolean notifyCertUpdates) {
    final Set<Watcher> downstreamWatchers = new HashSet<>();

    }
  }
      for (Watcher watcher : downstreamWatchers) {
    return watcher;
package io.grpc.xds.internal.security.certprovider;
    public synchronized void updateCertificate(PrivateKey key, List<X509Certificate> certChain) {

      checkNotNull(key, "key");
        sendLastSpiffeTrustMapUpdate(watcher);
  /** Starts the async cert refresh and watcher update cycle. */
    synchronized void addWatcher(Watcher watcher) {
    void clearValues() {
      }
    private Map<String, List<X509Certificate>> spiffeTrustMap;


      for (Watcher watcher : downstreamWatchers) {
import io.grpc.xds.internal.security.Closeable;
      this.spiffeTrustMap = spiffeTrustMap;
      if (trustedRoots != null) {
    }

 * See the License for the specific language governing permissions and
    this.notifyCertUpdates = notifyCertUpdates;
    @VisibleForTesting public Set<Watcher> getDownstreamWatchers() {
    public void updateSpiffeTrustMap(Map<String, List<X509Certificate>> spiffeTrustMap) {
      watcher.updateCertificate(privateKey, certChain);
      if (privateKey != null && certChain != null) {
   *     updateCertificate method. Implies the Provider is capable of minting certificates.
   *
 * distributed under the License is distributed on an "AS IS" BASIS,

    @Override
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
    @Override
 * <p>The plugin fetches certificates - root and optionally identity cert - required by xDS
    }
      }
  private final boolean notifyCertUpdates;

    void updateCertificate(PrivateKey key, List<X509Certificate> certChain);
      watcher.updateSpiffeTrustMap(spiffeTrustMap);
    @Override
 * <p>We may move this out of the internal package and make this an official API in the future.
    }
        sendLastTrustedRootsUpdate(watcher);
 * limitations under the License.

  }
   * @param notifyCertUpdates if true, the provider is required to call the watcher’s
 * security.
 */
   *     to call updateTrustedRoots to provide trusted-root updates.

 * you may not use this file except in compliance with the License.
    private List<X509Certificate> certChain;
      }

public abstract class CertificateProvider implements Closeable {
import java.util.HashSet;
 *
    }
      }
 *
    @VisibleForTesting
    }
      for (Watcher watcher : downstreamWatchers) {

 * You may obtain a copy of the License at


  public abstract void start();
      return null;
    }
      privateKey = key;
import java.util.Collections;
  private final DistributorWatcher watcher;
 * Unless required by applicable law or agreed to in writing, software
import java.util.Map;

        return certChain.get(0);
        sendLastCertificateUpdate(watcher);

      trustedRoots = null;
  }
    public synchronized void onError(Status errorStatus) {

import java.util.Set;
  public DistributorWatcher getWatcher() {

      if (certChain != null && !certChain.isEmpty()) {
import com.google.common.annotations.VisibleForTesting;
    return notifyCertUpdates;
   *     Used by server-side and mTLS client-side. Note the Provider is always required
    synchronized void removeWatcher(Watcher watcher) {
    void updateTrustedRoots(List<X509Certificate> trustedRoots);
    @Override

      }
      downstreamWatchers.clear();
 * Licensed under the Apache License, Version 2.0 (the "License");
      privateKey = null;
      }
    private void sendLastCertificateUpdate(Watcher watcher) {
import java.security.cert.X509Certificate;
      }
    }
 * using the certificate-provider config from the xDS server.
    private void sendLastSpiffeTrustMapUpdate(Watcher watcher) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  /** Releases all resources and stop cert refreshes and watcher updates. */
 *
        sendLastCertificateUpdate(watcher);

      this.trustedRoots = trustedRoots;
      clearValues();
      downstreamWatchers.add(watcher);
      return Collections.unmodifiableSet(downstreamWatchers);
    }
        sendLastTrustedRootsUpdate(watcher);
        sendLastSpiffeTrustMapUpdate(watcher);
  /**
    void close() {
    private List<X509Certificate> trustedRoots;

   */
  }
    void updateSpiffeTrustMap(Map<String, List<X509Certificate>> spiffeTrustMap);
  public boolean isNotifyCertUpdates() {
  @Override
  public interface Watcher {
 * Copyright 2020 The gRPC Authors



      downstreamWatchers.remove(watcher);
 *
   * Concrete subclasses will call this to register the {@link Watcher}.
  /** A watcher is registered to receive certificate updates. */
      certChain = null;
      checkNotNull(certChain, "certChain");
      if (spiffeTrustMap != null) {
    private PrivateKey privateKey;
        watcher.onError(errorStatus);
    }
      for (Watcher watcher : downstreamWatchers) {
    X509Certificate getLastIdentityCert() {
 * A plug-in that provides certificates required by the xDS security component and created
  public abstract void close();
  }
  public static final class DistributorWatcher implements Watcher {
   * @param watcher to register

    void onError(Status errorStatus);
      this.certChain = certChain;
    public synchronized void updateTrustedRoots(List<X509Certificate> trustedRoots) {
      }

      watcher.updateTrustedRoots(trustedRoots);

