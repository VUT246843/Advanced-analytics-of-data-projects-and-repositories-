      this.watcher = watcher;
    if (!notifyCertUpdates) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
 * used internally by gRPC and *not* a public API.



  private final class CertProviderFactory

  /** Gets the CertificateProviderStore singleton instance. */
    CertificateProvider.DistributorWatcher distWatcher = provider.getWatcher();
          certificateProviderRegistry.getProvider(key.pluginName);

      if (this == o) {
 * distributed under the License is distributed on an "AS IS" BASIS,
          + ", config="
 *
  private final ReferenceCountingMap<CertProviderKey, CertificateProvider> certProviderMap;
 * Global map of all ref-counted {@link CertificateProvider}s that have been instantiated in
    private final CertProviderKey key;
    }
  }
 */
          + certName
  }
  private synchronized Handle createProviderHelper(
 * the application. Also  propagates updates received from a {@link CertificateProvider} to all
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
        logger.log(Level.FINE, "Trying to get provider for notifyCertUpdates==true", uoe);
    @Override
      CertificateProviderProvider certProviderProvider =
        // ignore & log exception and fall thru to create a provider with actual value
  final class Handle implements Closeable {
    public CertificateProvider create(CertProviderKey key) {

          + '\''
  }

import java.util.logging.Level;
  private static final Logger logger = Logger.getLogger(CertificateProviderStore.class.getName());
    this.certificateProviderRegistry = certificateProviderRegistry;
      boolean notifyCertUpdates) {
      implements ReferenceCountingMap.ValueFactory<CertProviderKey, CertificateProvider> {
      if (!(o instanceof CertProviderKey)) {
}
   */
      Watcher watcher,
    return instance;
   *     incapable of sending cert updates when notifyCertUpdates is true.
import java.util.Objects;
    }
          + config
  private final CertificateProviderRegistry certificateProviderRegistry;
    public int hashCode() {
          + pluginName
    private CertProviderFactory() {
  }

   * @param notifyCertUpdates when true, the caller is interested in identity cert updates. When
      distWatcher.removeWatcher(watcher);
    public synchronized void close() {
      instance = new CertificateProviderStore(CertificateProviderRegistry.getInstance());
      certProviderMap.release(key, certProvider);
          + ", pluginName='"
import java.io.Closeable;
      String pluginName,
import com.google.common.annotations.VisibleForTesting;
          && Objects.equals(config, that.config);
    public boolean equals(Object o) {

import javax.annotation.concurrent.ThreadSafe;
   *     callbacks but may still receive these callbacks which should be ignored.

    public String toString() {
      String certName,
      return Objects.hash(certName, pluginName, notifyCertUpdates, config);
        String certName, String pluginName, boolean notifyCertUpdates, Object config) {

    }
      this.notifyCertUpdates = notifyCertUpdates;
      }
      this.config = config;
      CertificateProvider.DistributorWatcher distWatcher = certProvider.getWatcher();

/**
     */
      return "CertProviderKey{"
 * the {@link Watcher}s registered for that CertificateProvider. The Store is meant to be
import io.grpc.xds.internal.security.certprovider.CertificateProvider.Watcher;

 * you may not use this file except in compliance with the License.
 *
          + ", notifyCertUpdates="
      // we try to get a provider first for notifyCertUpdates==true always

      String pluginName,
          + '}';
    private final boolean notifyCertUpdates;
          && Objects.equals(pluginName, that.pluginName)
        return createProviderHelper(certName, pluginName, config, watcher, true);
    return new Handle(key, watcher, provider);
  public CertificateProviderStore(CertificateProviderRegistry certificateProviderRegistry) {
  }
    @VisibleForTesting
    final CertificateProvider certProvider;
        throw new IllegalArgumentException("Provider not found for " + key.pluginName);
    return createProviderHelper(certName, pluginName, config, watcher, notifyCertUpdates);
      String certName,
    CertProviderKey key = new CertProviderKey(certName, pluginName, notifyCertUpdates, config);

      this.pluginName = pluginName;
   * @throws UnsupportedOperationException if the plugin is incapable of sending cert updates when
      } catch (UnsupportedOperationException uoe) {
      Watcher watcher,
    @Override
    private final Object config;
 * Copyright 2020 The gRPC Authors
 * You may obtain a copy of the License at
      Object config,
package io.grpc.xds.internal.security.certprovider;
  }
   *     false, the caller cannot depend on receiving the {@link Watcher#updateCertificate}
  @VisibleForTesting
              key.config, new CertificateProvider.DistributorWatcher(), key.notifyCertUpdates);
    @Override
      }
   * Creates or retrieves a {@link CertificateProvider} instance, increments its ref-count and

    certProviderMap = new ReferenceCountingMap<>(new CertProviderFactory());
    private final String pluginName;
 * Unless required by applicable law or agreed to in writing, software
   *     notifyCertUpdates is true.
     * has reached 0.
    /**
      CertificateProvider certProvider = certProviderProvider.createCertificateProvider(
   * registers the watcher passed. Returns a {@link Handle} that can be {@link Handle#close()}d when
    }
          + "certName='"
     * decrements the ref-count. Releases the {@link CertificateProvider} if the ref-count
      if (certProviderProvider == null) {
    }
import java.util.logging.Logger;
      this.key = key;
     * Removes the associated {@link Watcher} for the {@link CertificateProvider} and
          + '\''
    if (instance == null) {
      this.certProvider = certProvider;
    distWatcher.addWatcher(watcher);
      Object config,
  private static final class CertProviderKey {
      this.certName = certName;
    CertificateProvider provider = certProviderMap.get(key);
   * the instance is no longer needed by the caller.
/*
 * limitations under the License.

  private static CertificateProviderStore instance;

  /**

      try {
   *
    private CertProviderKey(
      }
    }
      boolean notifyCertUpdates) {
    @Override
    private final String certName;
@ThreadSafe
          + notifyCertUpdates
    }
        return true;
  public static synchronized CertificateProviderStore getInstance() {
    private Handle(CertProviderKey key, Watcher watcher, CertificateProvider certProvider) {
 * See the License for the specific language governing permissions and
import io.grpc.xds.internal.security.ReferenceCountingMap;
    }
      return notifyCertUpdates == that.notifyCertUpdates
  public synchronized Handle createOrGetProvider(
  /** Opaque Handle returned by {@link #createOrGetProvider}. */
   * @throws IllegalArgumentException in case of errors in processing config or the plugin is
          && Objects.equals(certName, that.certName)
 *     http://www.apache.org/licenses/LICENSE-2.0
      certProvider.start();
      return certProvider;
      CertProviderKey that = (CertProviderKey) o;
    private final Watcher watcher;
public final class CertificateProviderStore {
        return false;
 */
    @Override
 *
  }
  @VisibleForTesting
      }
