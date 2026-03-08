     * @param  authType the key exchange algorithm used, e.g. "RSA", "DHE_DSS", etc
    }
  /**
    KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
   * {@link AdvancedTlsX509TrustManager#updateTrustCredentialsFromFile(File)}).
    }
    return updateTrustCredentials(trustCertFile, period, unit, executor);
          sslSocket.setSSLParameters(sslParams);

     * certificate is for the expected host. This setting is only appropriate when accompanied by
          "Files were unmodified before their initial update. Probably a bug.");
      throws IOException, GeneralSecurityException {
    checkTrusted(chain, authType, null, socket, false);
package io.grpc.util;
      String alias = Integer.toString(i);
 * Unless required by applicable law or agreed to in writing, software
     * @param  verifier SslSocketAndEnginePeerVerifier used for the current
    tmf.init(keyStore);
  @Override
    }
  public void checkServerTrusted(X509Certificate[] chain, String authType, Socket socket)
    updateTrustCredentials(trustCertFile);
    }
    TrustManager[] tms = tmf.getTrustManagers();
     */
          currentDelegateManager.checkServerTrusted(chain, authType, sslEngine);
          SSLSocket sslSocket = (SSLSocket)socket;
  /**
        }
    int i = 1;
     *

/*
import javax.net.ssl.X509ExtendedTrustManager;
      return new X509Certificate[0];
 * <code>new Builder().build().useSystemDefaultTrustCerts();</code>

    /**
    }
    long updatedTime = readAndUpdate(trustCertFile, 0);
      keyStore.setCertificateEntry(alias, cert);
      GeneralSecurityException {
   *
          sslParams.setEndpointIdentificationAlgorithm(algorithm);
import java.util.logging.Logger;

  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8024")
   * @param period the period between successive read-and-update executions
     * 1. Proper verification of the peer certificate chain <br>
   * {@link AdvancedTlsX509TrustManager#updateTrustCredentials(X509Certificate[])},
      updateTrustCredentials(certificates);
    File file;
   * Builds a new {@link AdvancedTlsX509TrustManager}. By default, no trust certificates are loaded
import java.io.FileInputStream;
  private class LoadFilePathExecution implements Runnable {
   * AdvancedTlsX509TrustManager#updateTrustCredentials(File, long, TimeUnit,
    long currentTime;
  private final Verification verification;
  }


    /**
   * Schedules a {@code ScheduledExecutorService} to read trust certificates from a local file path
   * @param executor the executor service we use to read and update the credentials
          "Want certificate verification but got null or empty certificates");
    FileInputStream inputStream = new FileInputStream(trustCertFile);
   */
      throws CertificateException {
        } else {
      unit = TimeUnit.MINUTES;
    this.delegateManager = createDelegateTrustManager(keyStore);
     * @param  peerCertChain  the certificate chain sent from the peer
 * You may obtain a copy of the License at
   *
      throw new CertificateException(NOT_ENOUGH_INFO_MESSAGE);
    void verifyPeerCertificate(X509Certificate[] peerCertChain, String authType, SSLEngine engine)
}
      }
  public static final class Builder {
    this.verification = verification;
    if (socketAndEnginePeerVerifier != null) {
            new LoadFilePathExecution(trustCertFile, updatedTime), period, period, unit);

      SslSocketAndEnginePeerVerifier socketAndEnginePeerVerifier) {
  }
    // Passing a null value of KeyStore would make {@code TrustManagerFactory} attempt to use
  public void checkServerTrusted(X509Certificate[] chain,  String authType, SSLEngine engine)

     * @return Builder with set verifier
     * Verifies the peer certificate chain. For more information, please refer to
     */
  public static Builder newBuilder() {
   * @param oldTime the time when the trust file is modified during last execution
   * If the provided period is less than 1 minute, it is automatically adjusted to 1 minute.
    // system-default trust CA certs.
   * Updates the trust certificates from a local file path.
  private static final Logger log = Logger.getLogger(AdvancedTlsX509TrustManager.class.getName());
          sslEngine.setSSLParameters(sslParams);
    if (updatedTime == 0) {
  }
     * logic themselves {@link SslSocketAndEnginePeerVerifier}) themselves. This includes: <br>
          "Files were unmodified before their initial update. Probably a bug.");
    @Override
    checkTrusted(chain, authType, engine, null, true);
import java.security.KeyStore;
  public enum Verification {
import javax.net.ssl.TrustManager;
      NoSuchAlgorithmException {
@IgnoreJRERequirement

   * @return an object that caller should close when the file refreshes are not needed
   * ScheduledExecutorService)}, {@link AdvancedTlsX509TrustManager#updateTrustCredentials
  @Override
   * returned Closeable before calling this method again or other update methods
   * Reads the trust certificates specified in the path location, and updates the key store if the
import java.util.concurrent.ScheduledExecutorService;
 */
     */
    return new Builder();
          SSLParameters sslParams = sslSocket.getSSLParameters();
  }
     *
   * (File, long, TimeUnit, ScheduledExecutorService)}.
  private volatile X509ExtendedTrustManager delegateManager = null;
  }

 * you may not use this file except in compliance with the License.
      throws CertificateException, KeyStoreException, NoSuchAlgorithmException {
   * @param unit the time unit of the initialDelay and period parameters
      throws CertificateException {
      return this;
      if (sslEngine != null) {

        checkNotNull(executor, "executor").scheduleWithFixedDelay(
    X509ExtendedTrustManager delegateManager = null;
   * modified time has changed since last read.
   * {@link AdvancedTlsX509TrustManager#updateTrustCredentials(X509Certificate[])},


 *
import java.security.NoSuchAlgorithmException;
          if (!(socket instanceof SSLSocket)) {
     * This setting has the same behavior on server-side as CERTIFICATE_AND_HOST_NAME_VERIFICATION.
  }
  public X509Certificate[] getAcceptedIssuers() {
     */
          SSLParameters sslParams = sslEngine.getSSLParameters();
import static com.google.common.base.Preconditions.checkNotNull;
      return new AdvancedTlsX509TrustManager(this.verification, this.socketAndEnginePeerVerifier);
              + TrustManagerFactory.getDefaultAlgorithm());
  }
    }
import com.google.errorprone.annotations.InlineMe;
  // Minimum allowed period for refreshing files with credential information.
   *
   * @return oldTime if failed or the modified time is not changed, otherwise the new modified time
        break;
   * @deprecated Use {@link #updateTrustCredentials(File)}
      }
  @Override
  }
      throws CertificateException {
   *
  }
import java.security.cert.CertificateException;
    }
    }
      throw new IOException(
  @Override
      ScheduledExecutorService executor) throws IOException, GeneralSecurityException {
     * Verification#CERTIFICATE_AND_HOST_NAME_VERIFICATION} value is used.
  /**
      return this;
      throws CertificateException {
   * Uses the default trust certificates stored on user's local system.
 * See the License for the specific language governing permissions and
        if (sslEngine != null) {
 * <p>For Android users: this class is only supported in API level 24 and above.
          "Provided refresh period of {0} {1} is too small. Default value of {2} minute(s) "
     * proper additional peer identity checks set through SslSocketAndEnginePeerVerifier. Failing to
    public Builder setVerification(Verification verification) {
  // Mainly used to avoid throwing IO Exceptions in java.io.Closeable.
import java.io.IOException;
  }
  private AdvancedTlsX509TrustManager(Verification verification,
    CERTIFICATE_AND_HOST_NAME_VERIFICATION,
import javax.net.ssl.SSLSocket;
  /**
     * @param  engine the engine used for this connection. This parameter can be null, which


  }
   * returned Closeable before calling this method again or other update methods
      ScheduledExecutorService executor) throws IOException, GeneralSecurityException {
   * Schedules a {@code ScheduledExecutorService} to read trust certificates from a local file path
  public Closeable updateTrustCredentialsFromFile(File trustCertFile, long period, TimeUnit unit,
    void verifyPeerCertificate(X509Certificate[] peerCertChain,  String authType, Socket socket)
  }

     * @param  peerCertChain  the certificate chain sent from the peer
  @InlineMe(replacement = "this.updateTrustCredentials(trustCertFile)")
            throw new CertificateException("socket is not a type of SSLSocket");
     *         indicates that implementations need not check the ssl parameters

    if (delegateManager == null) {
    }
   * @param trustCertFile  the file on disk holding the trust certificates
/**
   * Updates the current cached trust certificates as well as the key store.
      this.socketAndEnginePeerVerifier = verifier;
public final class AdvancedTlsX509TrustManager extends X509ExtendedTrustManager {

 * limitations under the License.
     * @param  socket the socket used for this connection. This parameter can be null, which
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    for (X509Certificate cert: trustCerts) {
        if (sslEngine != null) {
        socketAndEnginePeerVerifier.verifyPeerCertificate(chain, authType, sslEngine);
   */
    }
 */
      i++;
  @Deprecated
    }
    /**

      if (currentDelegateManager == null) {
     * This is the DEFAULT and RECOMMENDED mode for most applications.
  private static final String NOT_ENOUGH_INFO_MESSAGE =
    if (checkNotNull(unit, "unit").toMinutes(period) < MINIMUM_REFRESH_PERIOD_IN_MINUTES) {
    }
        throws CertificateException;
  /**
  }
  /**

        } else {
    return () -> future.cancel(false);

  private long readAndUpdate(File trustCertFile, long oldTime)
  @Override
    TrustManagerFactory tmf = TrustManagerFactory.getInstance(
    try {
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
   */
   * periodically, and updates the cached trust certs if there is an update. You must close the
  }
  private static final int MINIMUM_REFRESH_PERIOD_IN_MINUTES = 1;
   * Before scheduling the task, the method synchronously reads and updates trust certificates once.
  }
  public Closeable updateTrustCredentials(File trustCertFile, long period, TimeUnit unit,
    /**
import javax.net.ssl.TrustManagerFactory;
   */
      log.log(Level.FINE,
   * Before scheduling the task, the method synchronously reads and updates trust certificates once.
      this.verification = verification;
      throw new IllegalArgumentException(
          currentDelegateManager.checkClientTrusted(chain, authType, socket);
    }
    }
            + "previous CAs (file lastModified = %s)", file.lastModified()), e);
 * distributed under the License is distributed on an "AS IS" BASIS,
      return newTime;
    /**
      }
    void close();
import javax.net.ssl.SSLParameters;
  public interface SslSocketAndEnginePeerVerifier {
   * If the provided period is less than 1 minute, it is automatically adjusted to 1 minute.
          + "will be used.", new Object[] {period, unit.name(), MINIMUM_REFRESH_PERIOD_IN_MINUTES});
      } else {
    if (newTime == 0) {
        }
 * Licensed under the Apache License, Version 2.0 (the "License");
    if (newTime == oldTime) {
    this.socketAndEnginePeerVerifier = socketAndEnginePeerVerifier;
   * The verification mode when authenticating the peer certificate.
   * after the build. To load them, use one of the following methods: {@link
 * The basic instantiation pattern is
  public void checkServerTrusted(X509Certificate[] chain, String authType)
  public void updateTrustCredentialsFromFile(File trustCertFile) throws IOException,
     * @param  verification Verification mode used for the current AdvancedTlsX509TrustManager
    throw new CertificateException(NOT_ENOUGH_INFO_MESSAGE);
    if (this.delegateManager == null) {
     * Failing to do so will leave your application without any TLS-related protection. Keep in mind
      if (tm instanceof X509ExtendedTrustManager) {
      throw new CertificateException(


      inputStream.close();
     * Sets {@link SslSocketAndEnginePeerVerifier}, which methods will be called in addition to
   *
import java.io.File;
      } catch (IOException | GeneralSecurityException e) {
  }
   */
      Socket socket, boolean checkingServer) throws CertificateException {
    }
  public void updateTrustCredentials(X509Certificate[] trustCerts) throws IOException,
    }
        log.log(Level.SEVERE, String.format("Failed refreshing trust CAs from file. Using "

      throw new GeneralSecurityException(
     * {@code X509ExtendedTrustManager}.
   */
import java.net.Socket;
      }
  }
   * @param trustCertFile  the file on disk holding the trust certificates
      throw new GeneralSecurityException(
   * @param trustCertFile  the file on disk holding the trust certificates
  public void updateTrustCredentials(File trustCertFile) throws IOException,
    INSECURELY_SKIP_ALL_VERIFICATION,
   */
   * @param trustCerts the trust certificates that are going to be used
          "Certificate file not found or not readable: " + trustCertFile.getAbsolutePath());
    } finally {
    }
   * data(e.g. updateTrustCredentials) should not be called.
      throws CertificateException {
     * DANGEROUS: This SHOULD be used by advanced user intended to implement the entire verification
    keyStore.load(null, null);
  @InlineMe(replacement = "this.updateTrustCredentials(trustCertFile, period, unit, executor)")
      this.file = file;
    long newTime = checkNotNull(trustCertFile, "trustCertFile").lastModified();
            ? "HTTPS" : "";
    private Verification verification = Verification.CERTIFICATE_AND_HOST_NAME_VERIFICATION;
    public AdvancedTlsX509TrustManager build() throws CertificateException {
    checkTrusted(chain, authType, null, socket, true);

  /**
  }
   * Updates the trust certificates from a local file path.
     */
   * ({@link AdvancedTlsX509TrustManager#useSystemDefaultTrustCerts()},
      this.currentTime = currentTime;
     *         AdvancedTlsX509TrustManager
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
    private SslSocketAndEnginePeerVerifier socketAndEnginePeerVerifier;
    }
      return oldTime;
  /**
import java.security.GeneralSecurityException;
import io.grpc.ExperimentalApi;
    // Iterate over the returned trust managers, looking for an instance of X509TrustManager.
        throw new CertificateException("No trust roots configured");
import java.security.cert.X509Certificate;
import java.util.logging.Level;
  public interface Closeable extends java.io.Closeable {
     * that any loaded trust certificates will be ignored when using this mode.
    this.delegateManager = createDelegateTrustManager(null);
  public void checkClientTrusted(X509Certificate[] chain, String authType, Socket socket)
    public void run() {
     * {@code X509ExtendedTrustManager}.
    long updatedTime = readAndUpdate(trustCertFile, 0);
     *
import javax.net.ssl.SSLEngine;
        throws CertificateException;
 *     http://www.apache.org/licenses/LICENSE-2.0

          }
    }
     * verifying certificates.
   * @param period the period between successive read-and-update executions
 * Copyright 2021 The gRPC Authors
    private Builder() {}
     * setting it on the server side only performs certificate verification.


     * Sets {@link Verification}, mode when authenticating the peer certificate. By default, {@link
     * Verifies the peer certificate chain. For more information, please refer to
    if (updatedTime == 0) {
    checkTrusted(chain, authType, engine, null, false);
  public void useSystemDefaultTrustCerts() throws CertificateException, KeyStoreException,
  /**

    CERTIFICATE_ONLY_VERIFICATION,
    if (chain == null || chain.length == 0) {
 *
      throws CertificateException {
import java.security.KeyStoreException;

    if (this.verification != Verification.INSECURELY_SKIP_ALL_VERIFICATION) {
        socketAndEnginePeerVerifier.verifyPeerCertificate(chain, authType, socket);
    @Override
      X509Certificate[] certificates = CertificateUtils.getX509Certificates(inputStream);
 *

      period = MINIMUM_REFRESH_PERIOD_IN_MINUTES;

        String algorithm = this.verification == Verification.CERTIFICATE_AND_HOST_NAME_VERIFICATION
   * After this is used, functions that will provide new credential
     *
    public LoadFilePathExecution(File file, long currentTime) {
      try {
      GeneralSecurityException {
    throw new CertificateException(NOT_ENOUGH_INFO_MESSAGE);
   * ({@link AdvancedTlsX509TrustManager#useSystemDefaultTrustCerts()},
 * advanced TLS features, such as root certificate reloading and peer cert custom verification.
     * Setting this on the client side performs both certificate and hostname verification, while
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/8024")
  public void checkClientTrusted(X509Certificate[] chain, String authType)
    for (TrustManager tm : tms) {
  private final SslSocketAndEnginePeerVerifier socketAndEnginePeerVerifier;
    // If found, use that as the delegate trust manager.
   * {@link AdvancedTlsX509TrustManager#updateTrustCredentialsFromFile(File)}).
          "Failed to find X509ExtendedTrustManager with default TrustManager algorithm "
      if (checkingServer) {
     */
          currentDelegateManager.checkClientTrusted(chain, authType, sslEngine);
      X509ExtendedTrustManager currentDelegateManager = this.delegateManager;
  }
     * @param  authType the key exchange algorithm used, e.g. "RSA", "DHE_DSS", etc
  @Override
    checkNotNull(trustCerts, "trustCerts");
  public void checkClientTrusted(X509Certificate[] chain, String authType, SSLEngine engine)
   * @param trustCertFile  the file on disk holding the trust certificates
      }
   * @param unit the time unit of the initialDelay and period parameters

 *
      GeneralSecurityException {
      } else {
   * @param trustCertFile  the file on disk holding the trust certificates

     * do so will leave your applications vulnerable to MITM attacks.
   * @param executor the executor service we use to read and update the credentials
  private static X509ExtendedTrustManager createDelegateTrustManager(KeyStore keyStore)
     * 2. Proper checks of the identity of the peer certificate <br>
   * @return an object that caller should close when the file refreshes are not needed
  // It will be used when checkClientTrusted/checkServerTrusted is called with the {@code Socket} or
      "Not enough information to validate peer. SSLEngine or Socket required.";
    /**
  // The delegated trust manager used to perform traditional certificate verification.
   */
  @Deprecated
    final ScheduledFuture<?> future =
    /**
 * AdvancedTlsX509TrustManager is an {@code X509ExtendedTrustManager} that allows users to configure
    if (sslEngine == null && socket == null) {
  }
     * @return Builder with set verification
     *         indicates that implementations need not check the ssl parameters
  // Additional custom peer verification check.
        delegateManager = (X509ExtendedTrustManager) tm;
    public Builder setSslSocketAndEnginePeerVerifier(SslSocketAndEnginePeerVerifier verifier) {
     */
   * AdvancedTlsX509TrustManager#updateTrustCredentials(X509Certificate[])}, {@link

    return delegateManager;
  }

   *
  private void checkTrusted(X509Certificate[] chain, String authType, SSLEngine sslEngine,
  // the {@code SSLEngine} parameter.
    return this.delegateManager.getAcceptedIssuers();
        this.currentTime = readAndUpdate(this.file, this.currentTime);
     * DANGEROUS: Use trusted credentials to verify the certificate, but clients will not verify the
  @Override
          currentDelegateManager.checkServerTrusted(chain, authType, sslSocket);

   */
          sslParams.setEndpointIdentificationAlgorithm(algorithm);
   * periodically, and updates the cached trust certs if there is an update. You must close the
  }
        TrustManagerFactory.getDefaultAlgorithm());

    // Perform the additional peer cert check.
  }
   * @deprecated Use {@link #updateTrustCredentials(File, long ,TimeUnit, ScheduledExecutorService)}
