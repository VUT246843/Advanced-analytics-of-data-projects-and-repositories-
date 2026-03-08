import java.nio.file.NoSuchFileException;
          .updateCertificate(any(PrivateKey.class), certChainCaptor.capture());
import static org.mockito.Mockito.reset;
      String spiffeFile,
    @Override
    }
import org.junit.Before;
        .updateCertificate(any(PrivateKey.class), ArgumentMatchers.<X509Certificate>anyList());
    }
    commonErrorTest(
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));
    TestScheduledFuture<?> scheduledFuture =
    TestScheduledFuture<?> scheduledFuture =

    timeProvider.forwardTime(20, TimeUnit.SECONDS);
    public void forwardTime(long duration, TimeUnit unit) {
    verifyTimeServiceAndScheduledFuture();
      return false;
    timeProvider.forwardTime(1, TimeUnit.SECONDS);
    verify(timeService, times(1)).schedule(any(Runnable.class), eq(600L), eq(TimeUnit.SECONDS));
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_PEM_FILE;
  private void populateTarget(
    TestScheduledFuture<?> scheduledFuture =
    doReturn(scheduledFuture)
        new TestScheduledFuture<>();
  private final FakeTimeProvider timeProvider = new FakeTimeProvider();
  @Before
    provider.checkAndReloadCertificates();
    provider = new FileWatcherCertificateProvider(watcher, true, certFile, keyFile, null,
    provider =
    verifyWatcherUpdates(null, SERVER_1_PEM_FILE, null);
        assertThat(cause).hasMessageThat().contains(causeMessage);
        CLIENT_PEM_FILE, null, CA_PEM_FILE, null, NoSuchFileException.class, 0, 1, 0, 0, "key.pem");
    provider.checkAndReloadCertificates();
      List<X509Certificate> certChain = certChainCaptor.getValue();
    populateTarget(CLIENT_PEM_FILE, CLIENT_KEY_FILE, null, SPIFFE_TRUST_MAP_FILE, false,
  @Test
          Paths.get(spiffeTrustMapFile), REPLACE_EXISTING);
      int secondUpdateCertCount,
        1,
    provider.checkAndReloadCertificates();
    doReturn(scheduledFuture)
    verify(mockWatcher, times(updateCertCount))
      return false;
import java.security.cert.X509Certificate;
}
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));
  @Test
    populateTarget(SERVER_0_PEM_FILE, SERVER_0_KEY_FILE, null, null, false, false, false, false);
    provider.checkAndReloadCertificates();
        .when(timeService)
        new FileWatcherCertificateProvider(watcher, true, certFile, keyFile, rootFile, null, 600L,
        null, CLIENT_KEY_FILE, CA_PEM_FILE, null, NoSuchFileException.class, 0, 1, 0, 0,
    provider.checkAndReloadCertificates();
    }
    public boolean isCancelled() {
      String certFile,
  @Test
 *
    timeProvider.forwardTime(1, TimeUnit.SECONDS);
 * Unless required by applicable law or agreed to in writing, software
        new TestScheduledFuture<>();
          Paths.get(spiffeTrustMapFile), FileTime.fromMillis(timeProvider.currentTimeMillis()));
        .updateCertificate(any(PrivateKey.class), ArgumentMatchers.<X509Certificate>anyList());
    populateTarget(null, null, SERVER_1_PEM_FILE, null, false, false, false, false);
    verify(mockWatcher, times(2)).updateSpiffeTrustMap(ArgumentMatchers.anyMap());
        secondUpdateRootCount,
import java.util.concurrent.ScheduledExecutorService;
        new TestScheduledFuture<>();
          .getTempFileNameForResourcesFile(spiffeTrustMapFileSource);
    watcher = new DistributorWatcher();

import static com.google.common.truth.Truth.assertThat;

      String keyFile,
    @Override

    }
    } else {
    }
          Paths.get(rootFile), FileTime.fromMillis(timeProvider.currentTimeMillis()));
  public void getCertificate_missingCertFile() throws IOException, InterruptedException {
import org.junit.Rule;

        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));
import org.mockito.junit.MockitoRule;
      boolean deleteCurKey,
    @Override
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));

      for (String causeMessage : causeMessages) {
    provider.checkAndReloadCertificates();
    public long currentTimeMillis() {
        SERVER_0_PEM_FILE,

import java.nio.file.attribute.FileTime;


    @Override
import org.junit.runner.RunWith;
      certFileSource = CommonTlsContextTestsUtil.getTempFileNameForResourcesFile(certFileSource);
      throws IOException, InterruptedException {
      }
    keyFile = new File(tempFolder.getRoot(), KEY_FILE).getAbsolutePath();
        new TestScheduledFuture<>();
      ArgumentCaptor<Status> statusCaptor = ArgumentCaptor.forClass(Status.class);
    reset(mockWatcher);
    timeProvider.forwardTime(1, TimeUnit.SECONDS);
import io.grpc.xds.internal.security.CommonTlsContextTestsUtil;
  public void getCertificate_initialMissingCertFile() throws IOException {
import java.io.File;
    verifyWatcherUpdates(SERVER_0_PEM_FILE, SERVER_1_PEM_FILE, null);
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));
  @Test
      Files.copy(Paths.get(keyFileSource), Paths.get(keyFile), REPLACE_EXISTING);

      assertThat(status.getCode()).isEqualTo(code);
  public void getCertificate_badKeyFile() throws IOException, InterruptedException {
    }
    }
      return 0;
    verify(mockWatcher, never())
  }
  @Test
    verify(mockWatcher, never()).updateTrustedRoots(ArgumentMatchers.<X509Certificate>anyList());

      int updateRootCount,

    verifyWatcherErrorUpdates(
      Record(long timeout, TimeUnit unit) {

  static class TestScheduledFuture<V> implements ScheduledFuture<V> {
import java.security.PrivateKey;
    @Override
    public V get() {
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    verifyWatcherUpdates(SERVER_0_PEM_FILE, null, null);

        CERT0_EXPIRY_TIME_MILLIS - 610_000L - timeProvider.currentTimeMillis(),
  @Mock private ScheduledExecutorService timeService;
  private void verifyWatcherErrorUpdates(
    verify(timeService, never()).schedule(any(Runnable.class), any(Long.TYPE), any(TimeUnit.class));
        .when(timeService)
    TestScheduledFuture<?> scheduledFuture =

      boolean deleteCurSpiffeTrustMap,
    verifyWatcherErrorUpdates(Status.Code.UNKNOWN, NoSuchFileException.class, 0, 1, "cert.pem");
    reset(timeService);
  @Test
    provider.checkAndReloadCertificates();
import org.mockito.Mock;
    TestScheduledFuture<?> scheduledFuture =
  private static final String SPIFFE_TRUST_MAP_FILE = "spiffebundle.json";
      String... causeMessages) {
        java.security.spec.InvalidKeySpecException.class,
      assertThat(roots.get(0))
    doReturn(scheduledFuture)
    provider.checkAndReloadCertificates();
        TimeUnit.MILLISECONDS);
      }
      Throwable cause = status.getCause();
import static org.mockito.ArgumentMatchers.any;
    }
        .when(timeService)
      @SuppressWarnings("unchecked")
    } else {
        0,
      Files.copy(Paths.get(rootFileSource), Paths.get(rootFile), REPLACE_EXISTING);
        .when(timeService)
    certFile = new File(tempFolder.getRoot(), CERT_FILE).getAbsolutePath();
    reset(mockWatcher);
        causeMessages);
      Class<?> throwableType,
  private void commonErrorTest(
import static org.mockito.ArgumentMatchers.eq;
    if (keyFileSource != null) {
 */
  @Test
import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;
    TestScheduledFuture<?> scheduledFuture =
        CLIENT_PEM_FILE,

    ArrayList<Record> calls = new ArrayList<>();
    verifyWatcherUpdates(CLIENT_PEM_FILE, CA_PEM_FILE, null);
 *
  }
      verify(mockWatcher, times(1)).onError(statusCaptor.capture());
    }
    verifyTimeServiceAndScheduledFuture();

    populateTarget(CLIENT_PEM_FILE, CLIENT_KEY_FILE, CA_PEM_FILE, null, false, false, false, false);
      Files.copy(Paths.get(spiffeTrustMapFileSource),
    reset(mockWatcher, timeService);
    timeProvider.forwardTime(1, TimeUnit.SECONDS);
    doReturn(scheduledFuture)
    public boolean cancel(boolean mayInterruptIfRunning) {
          .updateCertificate(any(PrivateKey.class), ArgumentMatchers.<X509Certificate>anyList());
    doReturn(scheduledFuture)
          .isEqualTo(CommonTlsContextTestsUtil.getCertFromResourceName(rootPemFile));
      throws IOException, CertificateException {

  /**
        SPIFFE_TRUST_MAP_1_FILE, false, false, false, false);
    reset(timeService);
    }
    public long currentTimeNanos = TimeUnit.SECONDS.toNanos(1262332800); /* 2010-01-01 */
      assertThat(cause).isInstanceOf(throwableType);
    assertThat(provider.scheduledFuture.isCancelled()).isFalse();
import java.util.List;

    } else {
import static org.mockito.Mockito.never;
    }
  }
import static org.mockito.Mockito.verify;
    assertThat(provider.scheduledFuture).isNotNull();

      Files.delete(Paths.get(rootFile));
      verify(mockWatcher, never())
import java.util.concurrent.ScheduledFuture;
import java.nio.file.Paths;
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));

 * You may obtain a copy of the License at
      Files.delete(Paths.get(keyFile));
    TestScheduledFuture<?> scheduledFuture =
      String rootFile,
    populateTarget(null, CLIENT_KEY_FILE, CA_PEM_FILE, null, false, false, false, false);

    if (deleteCurKey) {

      Status status = statusCaptor.getValue();
import io.grpc.xds.internal.security.certprovider.CertificateProvider.DistributorWatcher;
      Status.Code code,
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_KEY_FILE;
    commonErrorTest(
        null, null, firstUpdateCertCount, firstUpdateRootCount, (String[]) null);
      currentTimeNanos += unit.toNanos(duration);
    verify(mockWatcher, times(updateRootCount))
  }
            new TestScheduledFuture<>();
        Status.Code.UNKNOWN,
    rootFile = new File(tempFolder.getRoot(), ROOT_FILE).getAbsolutePath();
        .when(timeService)
      boolean deleteCurCert,
 *
      String... causeMessages)
  private String keyFile;
    if (rootPemFile != null) {
          .isEqualTo(CommonTlsContextTestsUtil.getCertFromResourceName(certPemFile));
    verifyWatcherErrorUpdates(Status.Code.UNKNOWN, NoSuchFileException.class, 1, 0, "root.pem");
    }
  public void allUpdateSecondTime() throws IOException, CertificateException, InterruptedException {
    public V get(long timeout, TimeUnit unit) {

      Files.delete(Paths.get(certFile));
 *     http://www.apache.org/licenses/LICENSE-2.0
    populateTarget(CLIENT_PEM_FILE, CLIENT_KEY_FILE, CA_PEM_FILE, null, false, false, false, false);
  }
    doReturn(scheduledFuture)
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));
    }
    @Override public long currentTimeNanos() {


      Files.copy(Paths.get(certFileSource), Paths.get(certFile), REPLACE_EXISTING);
      String certFileSource,

    }
    doReturn(scheduledFuture)
    doReturn(scheduledFuture)
    provider.checkAndReloadCertificates();
    reset(mockWatcher);

    timeProvider.forwardTime(1, TimeUnit.SECONDS);
    doReturn(scheduledFuture)
    if (spiffeFile != null) {
  private String rootFile;
import org.junit.runners.JUnit4;
  private static final String CERT_FILE = "cert.pem";
      @SuppressWarnings("unchecked")
   * fixing it upsets a _lot_ of tests.

  }

  private void verifyWatcherUpdates(String certPemFile, String rootPemFile, String spiffeFile)
      ArgumentCaptor<List<X509Certificate>> certChainCaptor = ArgumentCaptor.forClass(List.class);
    public int compareTo(Delayed o) {
            timeService, timeProvider);
import java.nio.file.Files;
    verifyTimeServiceAndScheduledFuture();
import org.mockito.junit.MockitoJUnit;
    if (deleteCurSpiffeTrustMap) {
    }

        false, false, false);
        0,
      verify(mockWatcher, times(1)).updateSpiffeTrustMap(spiffeCaptor.capture());
import java.util.concurrent.Delayed;
      verify(mockWatcher, never()).updateSpiffeTrustMap(ArgumentMatchers.anyMap());
  private static final String ROOT_FILE = "root.pem";
    populateTarget(SERVER_0_PEM_FILE, SERVER_0_KEY_FILE, SERVER_1_PEM_FILE, null, false, false,
   * fails to align the wall-time API TimeProvider.currentTimeNanos() with currentTimeMillis() and
    } else {
  public void closeDoesNotScheduleNext() throws IOException, CertificateException {
    }
      verify(mockWatcher, never()).onError(any(Status.class));
    doReturn(scheduledFuture)
        false, false, false);
package io.grpc.xds.internal.security.certprovider;

  public void getCertificate_missingRootFile() throws IOException, InterruptedException {
    if (code == null && throwableType == null && causeMessages == null) {
  }
      List<X509Certificate> roots = rootsCaptor.getValue();
    commonErrorTest(
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_0_KEY_FILE;
import java.io.IOException;
    if (certFileSource != null) {
  }
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));
      return TimeUnit.NANOSECONDS.toMillis(currentTimeNanos);
import io.grpc.Status;
/*
        this.timeout = timeout;

import org.mockito.ArgumentMatchers;
  }
        CA_PEM_FILE,
    verify(timeService, times(1)).shutdownNow();
      Files.setLastModifiedTime(
  @Rule public TemporaryFolder tempFolder = new TemporaryFolder();
    verify(mockWatcher, never()).updateSpiffeTrustMap(ArgumentMatchers.anyMap());
  }
  private void verifyTimeServiceAndScheduledFuture() {
      Files.setLastModifiedTime(
  public void certAndKeyFileUpdateOnly()
  @Test
    }
    provider.checkAndReloadCertificates();
      return null;
        this.unit = unit;
   */

import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CA_PEM_FILE;
      Map<String, List<X509Certificate>> trustMap = spiffeCaptor.getValue();
    @Override
  }
          Paths.get(keyFile), FileTime.fromMillis(timeProvider.currentTimeMillis()));
  }
  }
      ArgumentCaptor<Map<String, List<X509Certificate>>> spiffeCaptor =
 * See the License for the specific language governing permissions and
    provider.checkAndReloadCertificates();
      verify(mockWatcher, times(1)).updateTrustedRoots(rootsCaptor.capture());
        secondUpdateCertCount,
    provider.checkAndReloadCertificates();
        .updateTrustedRoots(ArgumentMatchers.<X509Certificate>anyList());
    provider.checkAndReloadCertificates();
      throws IOException {
      boolean deleteCurRoot)
      String spiffeTrustMapFileSource,
  @Test
        .when(timeService)
  private String spiffeTrustMapFile;
        new TestScheduledFuture<>();
      Class<?> throwableType,
        certFile, keyFile, rootFile, spiffeFile, certFile == null, keyFile == null,

  private static final String KEY_FILE = "key.pem";
      int firstUpdateCertCount,
/** Unit tests for {@link FileWatcherCertificateProvider}. */
import java.util.concurrent.TimeUnit;
  }
    populateTarget(CLIENT_PEM_FILE, CLIENT_KEY_FILE, null, null, false, false, false, true);
    }
    populateTarget(CLIENT_PEM_FILE, CLIENT_KEY_FILE, CA_PEM_FILE, null, false, false, false, false);
    provider.checkAndReloadCertificates();
  public void spiffeTrustMapFileUpdateOnly() throws Exception {
   */
      assertThat(roots).hasSize(1);
  @Test
      calls.add(new Record(timeout, unit));
      ArgumentCaptor<List<X509Certificate>> rootsCaptor = ArgumentCaptor.forClass(List.class);
        null,
      assertThat(certChain.get(0))
    @Override
        .when(timeService)
    verifyWatcherErrorUpdates(

  }
        rootFile == null, spiffeFile == null);
        .when(timeService)
        spiffeTrustMapFile, 600L, timeService, timeProvider);
    timeProvider.forwardTime(
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));
  }
          ArgumentCaptor.forClass(Map.class);
        .when(timeService)
      int secondUpdateRootCount,
    populateTarget(CLIENT_PEM_FILE, CLIENT_KEY_FILE, CA_PEM_FILE, null, false, false, false, false);
    populateTarget(CLIENT_PEM_FILE, CLIENT_KEY_FILE, null, null, false, false, false, false);
      verify(mockWatcher, times(1))

public class FileWatcherCertificateProviderTest {
            .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));
      verify(mockWatcher, never()).updateTrustedRoots(ArgumentMatchers.<X509Certificate>anyList());
    reset(mockWatcher, timeService);
    public boolean isDone() {
import java.security.cert.CertificateException;
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SPIFFE_TRUST_MAP_1_FILE;
    populateTarget(SERVER_0_PEM_FILE, SERVER_0_KEY_FILE, SERVER_1_PEM_FILE,
    reset(mockWatcher, timeService);
      assertThat(trustMap).hasSize(2);
      String rootFileSource,
    doReturn(scheduledFuture)

  static class FakeTimeProvider implements TimeProvider {
    verifyWatcherErrorUpdates(null, null, 0, 0, (String[]) null);
import io.grpc.internal.TimeProvider;
      Files.setLastModifiedTime(
        .when(timeService)
    if (rootFileSource != null) {

      return null;
    watcher.addWatcher(mockWatcher);
import org.junit.Test;
            .when(timeService)
  public void setUp() throws IOException {
    doReturn(scheduledFuture)
  public void getCertificateAndCheckUpdates() throws IOException, CertificateException {
  }
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));
        false, false);
    provider.checkAndReloadCertificates();
    public long getDelay(TimeUnit unit) {
    populateTarget(CLIENT_PEM_FILE, CLIENT_KEY_FILE, CA_PEM_FILE, null, false, false, false, false);
        "cert.pem");
        .when(timeService)
    verify(mockWatcher, times(1)).updateSpiffeTrustMap(ArgumentMatchers.anyMap());

    doReturn(scheduledFuture)
      rootFileSource = CommonTlsContextTestsUtil.getTempFileNameForResourcesFile(rootFileSource);
   * Expire time of cert SERVER_0_PEM_FILE.
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));
  }

    if (spiffeTrustMapFileSource != null) {
 * Copyright 2020 The gRPC Authors
        new TestScheduledFuture<>();
        new TestScheduledFuture<>();
    }
    timeProvider.forwardTime(1, TimeUnit.SECONDS);
      throws IOException, CertificateException, InterruptedException {
  public void getCertificate_missingKeyFile() throws IOException, InterruptedException {
        .when(timeService)
    }
      String keyFileSource,
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
  /**
    populateTarget(

  private FileWatcherCertificateProvider provider;
    if (deleteCurRoot) {
        throwableType,
    verifyTimeServiceAndScheduledFuture();
    timeProvider.forwardTime(
    doReturn(scheduledFuture)

 * distributed under the License is distributed on an "AS IS" BASIS,

        CERT0_EXPIRY_TIME_MILLIS - 610_000L - timeProvider.currentTimeMillis(),
  private String certFile;
    provider.checkAndReloadCertificates();
      verify(mockWatcher, never()).onError(any(Status.class));
      spiffeTrustMapFileSource = CommonTlsContextTestsUtil

  @Mock private CertificateProvider.Watcher mockWatcher;
        new TestScheduledFuture<>();
      keyFileSource = CommonTlsContextTestsUtil.getTempFileNameForResourcesFile(keyFileSource);
@RunWith(JUnit4.class)
    provider.close();
  private DistributorWatcher watcher;
    }
      @SuppressWarnings("unchecked")
    populateTarget(CLIENT_PEM_FILE, CLIENT_KEY_FILE, null, SPIFFE_TRUST_MAP_1_FILE, false,
    TestScheduledFuture<?> scheduledFuture =
      int updateCertCount,
    provider.checkAndReloadCertificates();
import java.util.Map;
      int firstUpdateRootCount,
    static class Record {
    spiffeTrustMapFile = new File(tempFolder.getRoot(), SPIFFE_TRUST_MAP_FILE).getAbsolutePath();
    verifyTimeServiceAndScheduledFuture();
    }
      return 0;
import java.util.ArrayList;
    }
    timeProvider.forwardTime(1, TimeUnit.SECONDS);
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_PEM_FILE;
      TimeUnit unit;
import org.junit.rules.TemporaryFolder;
    TestScheduledFuture<?> scheduledFuture =
    if (certPemFile != null) {
import org.mockito.ArgumentCaptor;
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_0_PEM_FILE;
      long timeout;
          Paths.get(certFile), FileTime.fromMillis(timeProvider.currentTimeMillis()));
    provider.checkAndReloadCertificates();
  public void rootFileUpdateOnly() throws IOException, CertificateException, InterruptedException {


      verify(mockWatcher, never()).onError(any(Status.class));
import static org.mockito.Mockito.doReturn;
        .when(timeService)
    verifyTimeServiceAndScheduledFuture();
    reset(mockWatcher, timeService);
        0,
  static final long CERT0_EXPIRY_TIME_MILLIS = 1899853658000L;
        cause = cause.getCause();
import static org.mockito.Mockito.times;
      return currentTimeNanos;
    verify(mockWatcher, never()).updateSpiffeTrustMap(ArgumentMatchers.anyMap());
    populateTarget(SERVER_0_PEM_FILE, SERVER_0_KEY_FILE, SERVER_1_PEM_FILE, null, false, false,
        false, false);


 * you may not use this file except in compliance with the License.
  }
   * Fake TimeProvider that roughly mirrors FakeClock. Not using FakeClock because it incorrectly
      Files.setLastModifiedTime(
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));

    doReturn(scheduledFuture)
        "Neither RSA nor EC worked");
 * limitations under the License.
      assertThat(certChain).hasSize(1);
        TimeUnit.MILLISECONDS);
    assertThat(provider.scheduledFuture.isDone()).isFalse();

      Files.delete(Paths.get(spiffeTrustMapFile));
        .schedule(any(Runnable.class), any(Long.TYPE), eq(TimeUnit.SECONDS));
        .when(timeService)
      return false;
    if (deleteCurCert) {
