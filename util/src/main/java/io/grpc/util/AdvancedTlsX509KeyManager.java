  }
   * AdvancedTlsX509KeyManager#updateIdentityCredentials(File, File)}).
    return new UpdateResult(false, oldKeyTime, oldCertTime);
    File certFile;
   *
   */
   */

    File keyFile;
  @Deprecated
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void updateIdentityCredentialsFromFile(File keyFile, File certFile) throws IOException,
    updateIdentityCredentials(certFile, keyFile);
   * @return an object that caller should close when the file refreshes are not needed
    UpdateResult newResult = readAndUpdate(certFile, keyFile, 0, 0);
  @Override


import java.util.concurrent.TimeUnit;
   * @param oldCertTime the time when the certificate chain file is modified during last execution
  @Override
    return "default";
  }
  // Minimum allowed period for refreshing files with credential information.
        checkNotNull(executor, "executor").scheduleWithFixedDelay(
      this.keyTime = keyTime;
    return "default";
    void close();
 *
    }
  @Override
 * See the License for the specific language governing permissions and
   * @param keyFile  the file on disk holding the private key
        UpdateResult newResult = readAndUpdate(this.certFile, this.keyFile, this.currentKeyTime,

   * @param executor the executor service we use to read and update the credentials
          this.currentKeyTime = newResult.keyTime;
      long period, TimeUnit unit, ScheduledExecutorService executor) throws IOException,
  // The credential information to be sent to peers to prove our identity.
   * Schedules a {@code ScheduledExecutorService} to read private key and certificate chains from
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8024")

  public String chooseServerAlias(String keyType, Principal[] issuers, Socket socket) {
    this.keyInfo = new KeyInfo(checkNotNull(certs, "certs"), checkNotNull(key, "key"));
  public void updateIdentityCredentials(PrivateKey key, X509Certificate[] certs) {
  }
   * @param oldKeyTime the time when the private key file is modified during last execution
import java.util.concurrent.ScheduledFuture;
  }
          updateIdentityCredentials(certs, key);
      log.log(Level.FINE,
   * @return an object that caller should close when the file refreshes are not needed
  }
  @Override
    return updateIdentityCredentials(certFile, keyFile, period, unit, executor);
 * Licensed under the Apache License, Version 2.0 (the "License");
        if (newResult.success) {
   * updated. You must close the returned Closeable before calling this method again or other update
import static com.google.common.base.Preconditions.checkNotNull;
  public String chooseEngineServerAlias(String keyType, Principal[] issuers,
import java.util.Arrays;
    long keyTime;
   * @deprecated Use {@link #updateIdentityCredentials(File, File)} instead.
   * Schedules a {@code ScheduledExecutorService} to read certificate chains and private key from
import java.util.concurrent.ScheduledExecutorService;
    if (alias.equals("default")) {
    long currentKeyTime;

    public UpdateResult(boolean success, long certTime, long keyTime) {
        }
  private static final int MINIMUM_REFRESH_PERIOD_IN_MINUTES = 1 ;

  /**
  @Override
      GeneralSecurityException {
   * AdvancedTlsX509KeyManager#updateIdentityCredentials(File, File)}).
  /**
 * Copyright 2021 The gRPC Authors

   * @param keyFile  the file on disk holding the private key
   * @param executor the executor service we use to read and update the credentials

   */
    final X509Certificate[] certs;
  @InlineMe(replacement = "this.updateIdentityCredentials(certs, key)")
          "Provided refresh period of {0} {1} is too small. Default value of {2} minute(s) "
   * Before scheduling the task, the method synchronously executes {@code  readAndUpdate} once. The
   * Mainly used to avoid throwing IO Exceptions in java.io.Closeable.
  public PrivateKey getPrivateKey(String alias) {
    }
    if (newKeyTime != oldKeyTime && newCertTime != oldCertTime) {
      this.currentCertTime = 0;
   * @param unit the time unit of the initialDelay and period parameters
   *
    // The private key and the cert chain we will use to send to peers to prove our identity.
 * you may not use this file except in compliance with the License.
          certInputStream.close();
   * @deprecated Use {@link #updateIdentityCredentials(X509Certificate[], PrivateKey)}
    return "default";
 */
  }
      return Arrays.copyOf(this.keyInfo.certs, this.keyInfo.certs.length);
import com.google.errorprone.annotations.InlineMe;
      this.success = success;
   * #updateIdentityCredentials(File, File, long, TimeUnit, ScheduledExecutorService)} instead.
                + " chain from files. Using previous ones (certFile lastModified = %s, keyFile "
  public interface Closeable extends java.io.Closeable {
 * limitations under the License.
import java.util.logging.Level;
    long currentCertTime;
  private UpdateResult readAndUpdate(File certFile, File keyFile, long oldKeyTime, long oldCertTime)
    if (!newResult.success) {
  }
      return this.keyInfo.key;
      } finally {
        FileInputStream certInputStream = new FileInputStream(certFile);
  public String[] getClientAliases(String keyType, Principal[] issuers) {
    public void run() {
/**
   */
  public String chooseEngineClientAlias(String[] keyType, Principal[] issuers, SSLEngine engine) {
   */
import java.io.File;
                + "lastModified = %s)", certFile.lastModified(), keyFile.lastModified()), e);
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
   *
  public X509Certificate[] getCertificateChain(String alias) {
 */
    return new String[] {"default"};
   */
   * minimum refresh period of 1 minute is enforced.
    }
  @Deprecated
   *
      "this.updateIdentityCredentials(certFile, keyFile, period, unit, executor)")
   * @param certFile  the file on disk holding the certificate chain
    }
}
 * You may obtain a copy of the License at

      period = MINIMUM_REFRESH_PERIOD_IN_MINUTES;

 *     http://www.apache.org/licenses/LICENSE-2.0

 * advanced TLS features, such as private key and certificate chain reloading.
    public KeyInfo(X509Certificate[] certs, PrivateKey key) {
   * @param keyFile  the file on disk holding the private key
  /**
  private static class KeyInfo {
import javax.net.ssl.SSLEngine;
   * methods ({@link AdvancedTlsX509KeyManager#updateIdentityCredentials}, {@link

      this.certs = certs;
      GeneralSecurityException {
   * @param keyFile  the file on disk holding the private key
  public Closeable updateIdentityCredentials(File certFile, File keyFile,
    if (alias.equals("default")) {
   * @param certs  the certificate chain that is going to be used

          return new UpdateResult(true, newKeyTime, newCertTime);
   * updated. You must close the returned Closeable before calling this method again or other update
    if (checkNotNull(unit, "unit").toMinutes(period) < MINIMUM_REFRESH_PERIOD_IN_MINUTES) {
  }
   * @param certFile  the file on disk holding the certificate chain
   * @param period the period between successive read-and-update executions
   * Before scheduling the task, the method synchronously executes {@code  readAndUpdate} once. The
    }
  @Override

    }
    public LoadFilePathExecution(File certFile, File keyFile) {
   *
   *
   * @return the result of this update execution
    boolean success;
    return () -> future.cancel(false);
   * Updates certificate chains and the private key from the local file paths.
  private static class UpdateResult {
import java.io.FileInputStream;
  /**
package io.grpc.util;
   * @deprecated Use {@link
    return null;
    if (!newResult.success) {
        log.log(Level.SEVERE, String.format("Failed refreshing certificate and private key"
    // We only update when both the key and the certs are updated.
          X509Certificate[] certs = CertificateUtils.getX509Certificates(certInputStream);
      GeneralSecurityException {
      this.keyFile = keyFile;
 * AdvancedTlsX509KeyManager is an {@code X509ExtendedKeyManager} that allows users to configure
    }
  @InlineMe(replacement = "this.updateIdentityCredentials(certFile, keyFile)")
      throws IOException, GeneralSecurityException {
   * Updates the current cached private key and cert chains.
      SSLEngine engine) {
      FileInputStream keyInputStream = new FileInputStream(keyFile);
  }
  }
        }
            this.currentCertTime);
  private static final Logger log = Logger.getLogger(AdvancedTlsX509KeyManager.class.getName());
      try {

  public Closeable updateIdentityCredentialsFromFile(File keyFile, File certFile,
    long newCertTime = checkNotNull(certFile, "certFile").lastModified();
      throw new GeneralSecurityException(
   * the local file paths periodically, and update the cached identity credentials if they are both
  }
      this.key = key;
    }
   * Updates the private key and certificate chains from the local file paths.
  /**
  @Override
   */
      this.certTime = certTime;
    UpdateResult newResult = readAndUpdate(certFile, keyFile, 0, 0);
   * methods ({@link AdvancedTlsX509KeyManager#updateIdentityCredentials}, {@link
import java.security.cert.X509Certificate;
/*
    final PrivateKey key;
   *
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8024")
  public String chooseClientAlias(String[] keyType, Principal[] issuers, Socket socket) {

    updateIdentityCredentials(certs, key);
  /**
      }
      try {
      throw new GeneralSecurityException(
  }
    return null;
  }
  @Deprecated
 *
 *
      } catch (IOException | GeneralSecurityException e) {
  }
import java.util.logging.Logger;
   * @param certFile  the file on disk holding the certificate chain
    final ScheduledFuture<?> future =
    long newKeyTime = checkNotNull(keyFile, "keyFile").lastModified();
        keyInputStream.close();
import java.net.Socket;
   * @param certFile  the file on disk holding the certificate chain


  private class LoadFilePathExecution implements Runnable {
            new LoadFilePathExecution(certFile, keyFile), period, period, unit);
  }

  /**
  }
   * Reads the private key and certificates specified in the path locations. Updates {@code key} and

 * Unless required by applicable law or agreed to in writing, software
      long period, TimeUnit unit, ScheduledExecutorService executor) throws IOException,
      unit = TimeUnit.MINUTES;
public final class AdvancedTlsX509KeyManager extends X509ExtendedKeyManager {

      GeneralSecurityException {
   * Updates the current cached private key and cert chains.
    }
   * {@code cert} if both of their modified time changed since last read.
    @Override
   * @param keyFile  the file on disk holding the private key
    long certTime;
   * @param certs  the certificate chain that is going to be used

   * minimum refresh period of 1 minute is enforced.
    return "default";
   * @param key  the private key that is going to be used
  public String[] getServerAliases(String keyType, Principal[] issuers) {
   */
      }
  public void updateIdentityCredentials(X509Certificate[] certs, PrivateKey key) {
   * @param unit the time unit of the initialDelay and period parameters

import java.io.IOException;
import javax.net.ssl.X509ExtendedKeyManager;
   * @param period the period between successive read-and-update executions
  }

  public void updateIdentityCredentials(File certFile, File keyFile) throws IOException,
  /**

          this.currentCertTime = newResult.certTime;
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8024")
        try {
          "Files were unmodified before their initial update. Probably a bug.");

    @Override
  private volatile KeyInfo keyInfo;
          "Files were unmodified before their initial update. Probably a bug.");
        } finally {
   * the local file paths periodically, and update the cached identity credentials if they are both
          + "will be used.", new Object[] {period, unit.name(), MINIMUM_REFRESH_PERIOD_IN_MINUTES});
        PrivateKey key = CertificateUtils.getPrivateKey(keyInputStream);
   * @param certFile  the file on disk holding the certificate chain
import java.security.Principal;
  @InlineMe(replacement =
      this.certFile = certFile;
    }
import java.security.PrivateKey;
  @Override
import io.grpc.ExperimentalApi;
import java.security.GeneralSecurityException;
   * @param key  the private key that is going to be used
  }
      this.currentKeyTime = 0;

    return new String[] {"default"};
