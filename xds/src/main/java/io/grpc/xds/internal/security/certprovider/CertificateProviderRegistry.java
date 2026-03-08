  public synchronized void deregister(CertificateProviderProvider certificateProviderProvider) {

package io.grpc.xds.internal.security.certprovider;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * Licensed under the Apache License, Version 2.0 (the "License");
  }
    if (instance == null) {
 *
  }
  /**
   */
}
 *


    return providers.get(checkNotNull(name, "name"));
   *
  public synchronized void register(CertificateProviderProvider certificateProviderProvider) {
 * you may not use this file except in compliance with the License.
      instance = new CertificateProviderRegistry();
  }
  @Nullable

import com.google.common.annotations.VisibleForTesting;
  }
    providers.put(certificateProviderProvider.getName(), certificateProviderProvider);
 */
 *
import static com.google.common.base.Preconditions.checkNotNull;
 * You may obtain a copy of the License at
   * *only* used by the framework.
    providers.remove(certificateProviderProvider.getName());
   * @param certificateProviderProvider the provider that was added to the registry via
/** Maintains {@link CertificateProvider}s for all registered plugins. */

    checkNotNull(certificateProviderProvider, "certificateProviderProvider");
 *     http://www.apache.org/licenses/LICENSE-2.0
   */
  /**
  private final LinkedHashMap<String, CertificateProviderProvider> providers =
import javax.annotation.concurrent.ThreadSafe;
/*
  synchronized CertificateProviderProvider getProvider(String name) {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and
  @VisibleForTesting

   * Returns the CertificateProviderProvider for the given name, or {@code null} if no
@ThreadSafe
   *
 * Copyright 2020 The gRPC Authors
   * <p>If a provider with the same {@link CertificateProviderProvider#getName name} was already
   *                                    {@link #register}.
   * provider is found.  Each provider declares its name via {@link
   * CertificateProviderProvider#getName}. This is an internal method of the Registry

      instance.register(new FileWatcherCertificateProviderProvider());

   */
import javax.annotation.Nullable;
   * Register a {@link CertificateProviderProvider}.
 * limitations under the License.
      // TODO(sanjaypujare): replace with Java's SPI mechanism and META-INF resource
  /** Returns the singleton registry. */
  }
    return instance;
   * registered, this method will overwrite that provider.
    }
  private static CertificateProviderRegistry instance;
  public static synchronized CertificateProviderRegistry getInstance() {
 * Unless required by applicable law or agreed to in writing, software
   * Deregisters a provider.  No-op if the provider is not in the registry.
  /**
import java.util.LinkedHashMap;
    checkNotNull(certificateProviderProvider, "certificateProviderProvider");
  public CertificateProviderRegistry() {
      new LinkedHashMap<>();
public final class CertificateProviderRegistry {
