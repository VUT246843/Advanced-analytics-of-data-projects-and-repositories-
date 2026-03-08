  }
import io.grpc.internal.testing.TestUtils;

    CertificateProviderRegistry.getInstance().register(tmp);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
        TestUtils.class.getResourceAsStream("/certs/" + resourceName));
      return CertificateUtils.getX509Certificates(cert)[0];
import io.grpc.internal.FakeClock;


 *
          throws IOException, CertificateException {
            @Override
import java.util.concurrent.ScheduledExecutorService;
import java.io.IOException;
import io.grpc.xds.internal.security.certprovider.FileWatcherCertificateProviderProvider.ScheduledExecutorServiceFactory;
 * See the License for the specific language governing permissions and
 */
  }
            }
  /** Allow tests to register a provider using test clock.
}
          },
            new FileWatcherCertificateProviderProvider());
  static X509Certificate getCertFromResourceName(String resourceName)
  public static void register(final FakeClock fakeClock) {
  }

import io.grpc.util.CertificateUtils;
          TimeProvider.SYSTEM_TIME_PROVIDER);
 * Unless required by applicable law or agreed to in writing, software
/*
          throws Exception {
 * Copyright 2020 The gRPC Authors
              return fakeClock.getScheduledExecutorService();
    FileWatcherCertificateProviderProvider tmp = new FileWatcherCertificateProviderProvider(
 * You may obtain a copy of the License at
    CertificateProviderRegistry.getInstance().register(


 * you may not use this file except in compliance with the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.security.cert.X509Certificate;
            ScheduledExecutorService create() {
package io.grpc.xds.internal.security.certprovider;
    try (InputStream cert = TestUtils.class.getResourceAsStream("/certs/" + resourceName)) {
import io.grpc.internal.TimeProvider;
  public static void register0() {
import java.security.PrivateKey;
 * Licensed under the Apache License, Version 2.0 (the "License");
public class CommonCertProviderTestUtils {
import java.io.InputStream;
 *
        new ScheduledExecutorServiceFactory() {
 * distributed under the License is distributed on an "AS IS" BASIS,
  */
  static PrivateKey getPrivateKey(String resourceName)

    }
 *
        FileWatcherCertificateProvider.Factory.getInstance(),

    return CertificateUtils.getPrivateKey(
import java.security.cert.CertificateException;
 * limitations under the License.
