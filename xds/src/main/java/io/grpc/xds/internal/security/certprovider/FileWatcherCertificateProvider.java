import java.security.cert.X509Certificate;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      if (delaySeconds > refreshIntervalInSeconds) {
                certFile,
      ScheduledExecutorService scheduledExecutorService,
      }
  private final Path trustFile;
              getWatcher().updateCertificate(privateKey, Arrays.asList(certs));
    getWatcher().onError(Status.fromThrowable(t));
        String spiffeTrustMapFile,
  }
import static com.google.common.base.Preconditions.checkNotNull;
  }
final class FileWatcherCertificateProvider extends CertificateProvider implements Runnable {
        FileTime currentCertTime = Files.getLastModifiedTime(certFile);
      String trustFile,
            getWatcher().updateSpiffeTrustMap(new HashMap<>(trustBundle.getBundleMap()));
    }
      try {
            SpiffeUtil.SpiffeBundle trustBundle = SpiffeUtil
    checkArgument((trustFile != null || spiffeTrustMapFile != null),
    this.scheduledExecutorService =
          @Override
            byte[] rootFileContents = Files.readAllBytes(trustFile);
import io.grpc.internal.TimeProvider;
              try (ByteArrayInputStream rootStream = new ByteArrayInputStream(rootFileContents)) {
 * Copyright 2020 The gRPC Authors
                watcher,
  private FileTime lastModifiedTimeCert;
      DistributorWatcher watcher,
      scheduleNextRefreshCertificate(refreshIntervalInSeconds);
              boolean notifyCertUpdates,
  private long computeDelaySecondsToCertExpiry(X509Certificate lastCert) {
      } catch (Throwable t) {
      this.spiffeTrustMapFile = Paths.get(spiffeTrustMapFile);
        }
 *
        }
  private static final Logger logger =
      } catch (Throwable t) {
            lastModifiedTimeCert = currentCertTime;
            return new FileWatcherCertificateProvider(
          if (!currentSpiffeTime.equals(lastModifiedTimespiffeTrustMap)) {
package io.grpc.xds.internal.security.certprovider;
            FileTime currentRootTime2 = Files.getLastModifiedTime(trustFile);
        String certFile,
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
            lastModifiedTimespiffeTrustMap = currentSpiffeTime;
                spiffeTrustMapFile,
            lastModifiedTimeKey = currentKeyTime;
        logger.log(Level.SEVERE, "Uncaught exception!", t);
                timeProvider);
    this.keyFile = Paths.get(checkNotNull(keyFile, "keyFile"));
                keyFile,
 *     http://www.apache.org/licenses/LICENSE-2.0
      String certFile,
        if (!currentCertTime.equals(lastModifiedTimeCert)
          }
                .loadTrustBundleFromFile(spiffeTrustMapFile.toString());
        if (trustFile != null) {
              lastModifiedTimeRoot = currentRootTime;
    if (!shutdown) {
 * See the License for the specific language governing permissions and
  private void generateErrorIfCurrentCertExpired(Throwable t) {
      String spiffeTrustMapFile,
          byte[] keyFileContents = Files.readAllBytes(keyFile);
        TimeProvider timeProvider);
      TimeProvider timeProvider) {
  }
import java.util.logging.Logger;
  }
          FileTime currentKeyTime2 = Files.getLastModifiedTime(keyFile);
import java.nio.file.Files;

      }
        ScheduledExecutorService scheduledExecutorService,
        long refreshIntervalInSeconds,

      getWatcher().clearValues();
      } catch (Throwable t) {
 * limitations under the License.
              String spiffeTrustMapFile,
      this.trustFile = null;

        new Factory() {
        checkAndReloadCertificates();
 */
    return TimeUnit.NANOSECONDS.toSeconds(
  private final long refreshIntervalInSeconds;
  @VisibleForTesting
import static com.google.common.base.Preconditions.checkArgument;
              String keyFile,

        boolean notifyCertUpdates,
    }
                scheduledExecutorService,
          if (currentCertTime2.equals(currentCertTime) && currentKeyTime2.equals(currentKeyTime)) {
                trustFile,
      String keyFile,

import io.grpc.xds.internal.security.trust.CertificateUtils;
    }
    if (scheduledFuture != null) {
      scheduledFuture = scheduledExecutorService.schedule(this, delayInSeconds, TimeUnit.SECONDS);
      long refreshIntervalInSeconds,
        generateErrorIfCurrentCertExpired(t);
          byte[] certFileContents = Files.readAllBytes(certFile);
  private final TimeProvider timeProvider;
              String certFile,

    X509Certificate currentCert = getWatcher().getLastIdentityCert();
/** Implementation of {@link CertificateProvider} for file watching cert provider. */
  @VisibleForTesting ScheduledFuture<?> scheduledFuture;
      scheduledFuture.cancel(true);
    if (!shutdown) {
        "either trustFile or spiffeTrustMapFile must be present");
      } catch (Throwable t) {
  }
  private final Path spiffeTrustMapFile;
    } finally {
                getWatcher().updateTrustedRoots(Arrays.asList(caCerts));
    this.refreshIntervalInSeconds = refreshIntervalInSeconds;
      // The current cert is going to expire in less than {@link refreshIntervalInSeconds}
  private boolean shutdown;
import java.util.concurrent.TimeUnit;
  private final ScheduledExecutorService scheduledExecutorService;
}
        getWatcher().onError(Status.fromThrowable(t));
        DistributorWatcher watcher,
      return DEFAULT_INSTANCE;
    scheduleNextRefreshCertificate(/* delayInSeconds= */0);
  }
/*
  private final Path certFile;
              DistributorWatcher watcher,

import java.io.ByteArrayInputStream;
      this.spiffeTrustMapFile = null;
  void checkAndReloadCertificates() {
        }
      try {
        return;
 * You may obtain a copy of the License at
  @Override
          }
              X509Certificate[] certs = CertificateUtils.toX509Certificates(certStream);
      Logger.getLogger(FileWatcherCertificateProvider.class.getName());
      // Clear the current cert and notify our watchers thru {@code onError}
    }

            }

    if (currentCert != null) {
    }
          FileTime currentRootTime = Files.getLastModifiedTime(trustFile);
        checkNotNull(scheduledExecutorService, "scheduledExecutorService");
        String trustFile,
          }
import java.nio.file.Path;
      try {
              TimeProvider timeProvider) {
import java.util.concurrent.ScheduledFuture;
          FileTime currentCertTime2 = Files.getLastModifiedTime(certFile);
 *
      boolean notifyCertUpdates,
          if (!currentRootTime.equals(lastModifiedTimeRoot)) {
              }

    if (spiffeTrustMapFile != null) {
  FileWatcherCertificateProvider(

    checkNotNull(lastCert, "lastCert");
  public void start() {
import io.grpc.internal.SpiffeUtil;
                X509Certificate[] caCerts = CertificateUtils.toX509Certificates(rootStream);
    static Factory getInstance() {
            if (currentRootTime2.equals(currentRootTime)) {
import java.nio.file.Paths;
    scheduledExecutorService.shutdownNow();
            try (ByteArrayInputStream certStream = new ByteArrayInputStream(certFileContents);

        FileTime currentKeyTime = Files.getLastModifiedTime(keyFile);

    this.timeProvider = checkNotNull(timeProvider, "timeProvider");
              ScheduledExecutorService scheduledExecutorService,
      try {
 *
import java.util.logging.Level;
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.Status;
  private FileTime lastModifiedTimeKey;
import java.security.PrivateKey;
  public synchronized void close() {
          FileWatcherCertificateProvider create(
import java.nio.file.attribute.FileTime;
  private synchronized void scheduleNextRefreshCertificate(long delayInSeconds) {
 * Unless required by applicable law or agreed to in writing, software
        }
    getWatcher().close();
  @Override

  @Override
            - timeProvider.currentTimeNanos());
import java.util.concurrent.ScheduledExecutorService;

import com.google.common.annotations.VisibleForTesting;
                notifyCertUpdates,
// TODO(sanjaypujare): abstract out common functionality into an an abstract superclass
        String keyFile,
  public void run() {
              long refreshIntervalInSeconds,
                refreshIntervalInSeconds,
        TimeUnit.MILLISECONDS.toNanos(lastCert.getNotAfter().getTime())
            }
        getWatcher().onError(Status.fromThrowable(t));
  @SuppressWarnings("JdkObsolete")
              PrivateKey privateKey = CertificateUtils.getPrivateKey(keyStream);
          Thread.currentThread().interrupt();
    }
        if (spiffeTrustMapFile != null) {
  private FileTime lastModifiedTimeRoot;
    super(watcher, notifyCertUpdates);
import java.util.Arrays;

    shutdown = true;
    }
    try {
          }
 * you may not use this file except in compliance with the License.
    this.certFile = Paths.get(checkNotNull(certFile, "certFile"));
                ByteArrayInputStream keyStream = new ByteArrayInputStream(keyFileContents)) {
            && !currentKeyTime.equals(lastModifiedTimeKey)) {
          FileTime currentSpiffeTime = Files.getLastModifiedTime(spiffeTrustMapFile);
      }
  }
      this.trustFile = Paths.get(trustFile);
    } else {
    private static final Factory DEFAULT_INSTANCE =
  private final Path keyFile;
    abstract FileWatcherCertificateProvider create(
  }
  private FileTime lastModifiedTimespiffeTrustMap;
        logger.log(Level.FINER, "reload certificate error", t);
import java.util.HashMap;
  }
      }
        if (t instanceof InterruptedException) {
      scheduledFuture = null;
        };
      long delaySeconds = computeDelaySecondsToCertExpiry(currentCert);
  abstract static class Factory {
              String trustFile,
