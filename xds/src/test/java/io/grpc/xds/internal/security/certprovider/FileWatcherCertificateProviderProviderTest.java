            eq("/var/run/gke-spiffe/certs/certificates.pem"),
    ScheduledExecutorService mockService = mock(ScheduledExecutorService.class);
import static org.mockito.Mockito.when;
            eq("/var/run/gke-spiffe/certs/ca_certificates.pem"),
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();

 *

        new CertificateProvider.DistributorWatcher();
  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
    ScheduledExecutorService mockService = mock(ScheduledExecutorService.class);
    } catch (NullPointerException npe) {
      "{\n"
    provider.createCertificateProvider(map, distWatcher, true);
          + " \"/var/run/gke-spiffe/certs/spiffe_bundle.json\""
  }
      "{\n"
            fileWatcherCertificateProviderFactory, scheduledExecutorServiceFactory, timeProvider);
        new CertificateProvider.DistributorWatcher();
import org.junit.Test;
          + "        \"private_key_file\": \"/var/run/gke-spiffe/certs/private_key3.pem\","
    Map<String, ?> map = (Map<String, ?>) JsonParser.parse(FULL_FILE_WATCHER_WITH_SPIFFE_CONFIG);
    verify(fileWatcherCertificateProviderFactory, times(1))
      assertThat(iae).hasMessageThat().isEqualTo("refreshInterval needs to be greater than 0");
import java.util.Collection;
 * limitations under the License.
      scheduledExecutorServiceFactory;
            eq(timeProvider));
        new FileWatcherCertificateProviderProvider(
          + "        \"certificate_file\": \"/var/run/gke-spiffe/certs/certificates2.pem\","
            eq(mockService),
          + "        \"ca_certificate_file\": \"/var/run/gke-spiffe/certs/ca_certificates4.pem\","
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    ScheduledExecutorService mockService = mock(ScheduledExecutorService.class);
    } catch (NullPointerException npe) {

  private boolean originalEnableSpiffe;
            eq(timeProvider));
import static org.junit.Assert.fail;
    when(scheduledExecutorServiceFactory.create()).thenReturn(mockService);
      assertThat(npe).hasMessageThat().isEqualTo("'private_key_file' is required in the config");
            eq(7890L),
          + "        \"refresh_interval\": \"7890s\""
            eq("/var/run/gke-spiffe/certs/private_key.pem"),
    @SuppressWarnings("unchecked")
          + "        \"spiffe_trust_bundle_map_file\":"
import org.junit.runner.RunWith;
    CertificateProviderProvider certProviderProvider =
      provider.createCertificateProvider(map, distWatcher, true);
      provider.createCertificateProvider(map, distWatcher, true);
  public void providerRegisteredName() {
            eq("/var/run/gke-spiffe/certs/certificates2.pem"),
    ScheduledExecutorService mockService = mock(ScheduledExecutorService.class);
import org.junit.Assume;
  public static Collection<Boolean> data() {


    FileWatcherCertificateProviderProvider.enableSpiffe = originalEnableSpiffe;
      assertThat(npe).hasMessageThat().isEqualTo("'certificate_file' is required in the config");
}
          + "        \"ca_certificate_file\": \"/var/run/gke-spiffe/certs/ca_certificates.pem\""
    provider =
  }
  private static final String MISSING_ROOT_AND_SPIFFE_CONFIG =
          + "        \"spiffe_trust_bundle_map_file\":"
  private static final String MISSING_KEY_CONFIG =
            eq("/var/run/gke-spiffe/certs/private_key3.pem"),
    CertificateProvider.DistributorWatcher distWatcher =
            eq("/var/run/gke-spiffe/certs/spiffe_bundle.json"),
          + "        \"ca_certificate_file\": \"/var/run/gke-spiffe/certs/ca_certificates.pem\""
  @Test
          + "        \"certificate_file\": \"/var/run/gke-spiffe/certs/certificates.pem\","
        new CertificateProvider.DistributorWatcher();
import org.mockito.Mock;
      fail("exception expected");
        (FileWatcherCertificateProviderProvider) certProviderProvider;
            eq(600L),
    String expectedMessage = enableSpiffe ? "either 'ca_certificate_file' or "
            eq(null),
    when(scheduledExecutorServiceFactory.create()).thenReturn(mockService);
            eq(600L),
      "{\n"
import org.junit.Rule;
            eq("/var/run/gke-spiffe/certs/certificates2.pem"),
          + "      }";
        .create(
  @Test
    }
    provider.createCertificateProvider(map, distWatcher, true);
  @Mock private TimeProvider timeProvider;
    @SuppressWarnings("unchecked")
            eq("/var/run/gke-spiffe/certs/spiffe_bundle.json"),
  private static final String ZERO_REFRESH_INTERVAL =
            eq("/var/run/gke-spiffe/certs/certificates.pem"),
      provider.createCertificateProvider(map, distWatcher, true);
    try {
import java.util.concurrent.ScheduledExecutorService;
            eq("/var/run/gke-spiffe/certs/private_key.pem"),
          + "        \"private_key_file\": \"/var/run/gke-spiffe/certs/private_key.pem\","

import static org.mockito.ArgumentMatchers.eq;

        .create(
      "{\n"

  @Test
          + "        \"refresh_interval\": \"7890s\""
          + "        \"ca_certificate_file\": \"/var/run/gke-spiffe/certs/ca_certificates.pem\""
    } catch (IllegalArgumentException iae) {
            eq(timeProvider));
          + "        \"private_key_file\": \"/var/run/gke-spiffe/certs/private_key.pem\","
    CertificateProvider.DistributorWatcher distWatcher =
            eq(timeProvider));
    provider.createCertificateProvider(map, distWatcher, true);
        .create(
 *
  public void createProvider_fullConfig() throws IOException {
    Map<String, ?> map = (Map<String, ?>) JsonParser.parse(MISSING_ROOT_AND_SPIFFE_CONFIG);
            eq(null),
          + "      }";
  }

    FileWatcherCertificateProviderProvider.enableSpiffe = enableSpiffe;

 * See the License for the specific language governing permissions and
          + "        \"ca_certificate_file\": \"/var/run/gke-spiffe/certs/ca_certificates4.pem\","
            eq(distWatcher),
 * Licensed under the Apache License, Version 2.0 (the "License");
          + "        \"certificate_file\": \"/var/run/gke-spiffe/certs/certificates.pem\","
    Map<String, ?> map = (Map<String, ?>) JsonParser.parse(MINIMAL_FILE_WATCHER_CONFIG);
            .getProvider(FileWatcherCertificateProviderProvider.FILE_WATCHER_PROVIDER_NAME);
    Assume.assumeTrue(enableSpiffe);
  private static final String MINIMAL_FILE_WATCHER_WITH_SPIFFE_CONFIG =
            eq(null),
        CertificateProviderRegistry.getInstance()
    provider.createCertificateProvider(map, distWatcher, true);
 * Copyright 2020 The gRPC Authors
import org.junit.runners.Parameterized.Parameters;
  private static final String MISSING_CERT_CONFIG =

          + "        \"private_key_file\": \"/var/run/gke-spiffe/certs/private_key.pem\""
      "{\n"
      "{\n"
import java.io.IOException;
    Assume.assumeTrue(enableSpiffe);
import static org.mockito.Mockito.times;
      "{\n"
          + "        \"private_key_file\": \"/var/run/gke-spiffe/certs/private_key.pem\","
          + "        \"certificate_file\": \"/var/run/gke-spiffe/certs/certificates.pem\","
    ScheduledExecutorService mockService = mock(ScheduledExecutorService.class);
          + "        \"private_key_file\": \"/var/run/gke-spiffe/certs/private_key3.pem\","
    when(scheduledExecutorServiceFactory.create()).thenReturn(mockService);
    @SuppressWarnings("unchecked")
    Map<String, ?> map = (Map<String, ?>) JsonParser.parse(MISSING_CERT_CONFIG);
    CertificateProvider.DistributorWatcher distWatcher =
      fail("exception expected");

            eq(mockService),
        new CertificateProvider.DistributorWatcher();
            eq(7890L),
          + "      }";
    verify(fileWatcherCertificateProviderFactory, times(1))
  }
import static com.google.common.truth.Truth.assertThat;
  private static final String FULL_FILE_WATCHER_CONFIG =
    FileWatcherCertificateProviderProvider fileWatcherCertificateProviderProvider =
 * you may not use this file except in compliance with the License.
      fail("exception expected");
import org.junit.After;
  public boolean enableSpiffe;
import org.junit.runners.Parameterized.Parameter;
          + "      }";
import org.mockito.junit.MockitoRule;
      assertThat(npe).hasMessageThat().isEqualTo(expectedMessage);
    verify(fileWatcherCertificateProviderFactory, times(1))
  public void createProvider_minimalConfig() throws IOException {
  }
  public void createProvider_missingRoot_expectException() throws IOException {
  }
        : "'ca_certificate_file' is required in the config";
    Map<String, ?> map = (Map<String, ?>) JsonParser.parse(FULL_FILE_WATCHER_CONFIG);
  private FileWatcherCertificateProviderProvider provider;
            new CertificateProvider.DistributorWatcher();
  }
public class FileWatcherCertificateProviderProviderTest {
          + "        \"private_key_file\": \"/var/run/gke-spiffe/certs/private_key3.pem\","



      "{\n"
import com.google.common.collect.ImmutableList;
 * Unless required by applicable law or agreed to in writing, software
@RunWith(Parameterized.class)
    }
  @After
/*
            eq(distWatcher),

  public void createProvider_zeroRefreshInterval() throws IOException {
  }
        .create(
    when(scheduledExecutorServiceFactory.create()).thenReturn(mockService);
            eq(null),
            eq(mockService),
    CertificateProvider.DistributorWatcher distWatcher =
            eq(distWatcher),


          + "        \"certificate_file\": \"/var/run/gke-spiffe/certs/certificates2.pem\","

        + "'spiffe_trust_bundle_map_file' is required in the config"
  @Parameters(name = "enableSpiffe={0}")
package io.grpc.xds.internal.security.certprovider;
  public void setUp() throws IOException {
  @Before
    CertificateProvider.DistributorWatcher distWatcher =
  @Mock private FileWatcherCertificateProviderProvider.ScheduledExecutorServiceFactory
    Map<String, ?> map = (Map<String, ?>) JsonParser.parse(MISSING_KEY_CONFIG);
            eq(true),
          + "      }";
    try {
import java.util.Map;
  @Mock FileWatcherCertificateProvider.Factory fileWatcherCertificateProviderFactory;
      provider.createCertificateProvider(map, distWatcher, true);
import static org.mockito.Mockito.verify;

    } catch (NullPointerException npe) {
            eq(mockService),
  @Test
    originalEnableSpiffe = FileWatcherCertificateProviderProvider.enableSpiffe;
    @SuppressWarnings("unchecked")
  private static final String FULL_FILE_WATCHER_WITH_SPIFFE_CONFIG =
  @Parameter
    CertificateProvider.DistributorWatcher distWatcher =
  }
import org.junit.Before;
          + " \"/var/run/gke-spiffe/certs/spiffe_bundle.json\","

    when(scheduledExecutorServiceFactory.create()).thenReturn(mockService);
    Map<String, ?> map = (Map<String, ?>) JsonParser.parse(ZERO_REFRESH_INTERVAL);
    return ImmutableList.of(true, false);
        new CertificateProvider.DistributorWatcher();
    }
    CertificateProvider.DistributorWatcher distWatcher =

        .isSameInstanceAs(FileWatcherCertificateProvider.Factory.getInstance());
    Map<String, ?> map = (Map<String, ?>) JsonParser.parse(MINIMAL_FILE_WATCHER_WITH_SPIFFE_CONFIG);
          + "      }";
import org.mockito.junit.MockitoJUnit;
  }
    @SuppressWarnings("unchecked")

import io.grpc.internal.JsonParser;
          + "      }";
  private static final String MINIMAL_FILE_WATCHER_CONFIG =
  public void createProvider_missingCert_expectException() throws IOException {
            eq(distWatcher),
        new CertificateProvider.DistributorWatcher();
  @Test

  public void restoreEnvironment() {
          + "      }";
  public void createProvider_missingKey_expectException() throws IOException {
          + "        \"refresh_interval\": \"0s\""
            eq(true),
            eq(true),
            eq("/var/run/gke-spiffe/certs/ca_certificates4.pem"),
import org.junit.runners.Parameterized;
/** Unit tests for {@link FileWatcherCertificateProviderProvider}. */
    verify(fileWatcherCertificateProviderFactory, times(1))
import static org.mockito.Mockito.mock;
  }
    CertificateProvider.DistributorWatcher distWatcher =
 * You may obtain a copy of the License at
 *
    @SuppressWarnings("unchecked")
  public void createProvider_spiffeConfig() throws IOException {
          + "        \"certificate_file\": \"/var/run/gke-spiffe/certs/certificates2.pem\","
    assertThat(certProviderProvider).isInstanceOf(FileWatcherCertificateProviderProvider.class);
  public void createProvider_minimalSpiffeConfig() throws IOException {
 * distributed under the License is distributed on an "AS IS" BASIS,
    @SuppressWarnings("unchecked")
import io.grpc.internal.TimeProvider;
 */
    try {
          + "        \"certificate_file\": \"/var/run/gke-spiffe/certs/certificates.pem\","
  @Test
    }
  @Test
    try {
        new CertificateProvider.DistributorWatcher();
    @SuppressWarnings("unchecked")

            eq("/var/run/gke-spiffe/certs/private_key3.pem"),
          + "        \"ca_certificate_file\": \"/var/run/gke-spiffe/certs/ca_certificates4.pem\","
  }
            eq(true),

  @Test
    assertThat(fileWatcherCertificateProviderProvider.fileWatcherCertificateProviderFactory)
      fail("exception expected");
