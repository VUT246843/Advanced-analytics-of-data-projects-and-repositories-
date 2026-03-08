public interface CertificateProviderProvider {
package io.grpc.xds.internal.security.certprovider;
/*
   */
 * limitations under the License.
   * @throws UnsupportedOperationException if the plugin is incapable of sending cert updates when
   * @param config configuration needed by the Provider to create the CertificateProvider. A form of
  /**
   *     JSON that the Provider understands e.g. a string or a key-value Map.
   * @throws IllegalArgumentException in case of errors in processing config.
  /** Returns the unique name of the {@link CertificateProvider} plugin. */
 */

import io.grpc.xds.internal.security.certprovider.CertificateProvider.Watcher;
   *     notifyCertUpdates is true.
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.
   * Creates a {@link CertificateProvider} plugin.
 * distributed under the License is distributed on an "AS IS" BASIS,

   *     updateCertificate method. Implies the Provider is capable of minting certificates. Used
}
  CertificateProvider createCertificateProvider(
   *     updateTrustedRoots to provide trusted-root updates.
import io.grpc.Internal;
   *
 */
 * move this out of the internal package and make this an official API in the future.
 * Copyright 2020 The gRPC Authors

 * See the License for the specific language governing permissions and
   * @param watcher A {@link Watcher} to receive updates from the CertificateProvider
 * Provider of {@link CertificateProvider}s. Implemented by the implementer of the plugin. We may
  String getName();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
/**
 *

 *
 * Licensed under the Apache License, Version 2.0 (the "License");
      Object config, CertificateProvider.DistributorWatcher watcher, boolean notifyCertUpdates);
@Internal
   * @param notifyCertUpdates if true, the provider is required to call the watcher’s
 *
   *     by server-side and mTLS client-side. Note the Provider is always required  to call
