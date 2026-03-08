  }
 *

   */
import java.security.KeyStore;
      Throwable root = Throwables.getRootCause(t);
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
      return (X509Certificate) cf.generateCertificate(in);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      in.close();

 * distributed under the License is distributed on an "AS IS" BASIS,
    try {

    OutputStream os = new BufferedOutputStream(new FileOutputStream(tmpFile));
    try {
   * {@link #TEST_SERVER_HOST}.
        TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
import java.io.BufferedOutputStream;
      if (root instanceof UnsatisfiedLinkError && root.getMessage() != null
 * Internal utility functions useful for writing tests.
      // Conscrypt uses a newer version of glibc than available on RHEL 6
    try {
    BufferedInputStream in = new BufferedInputStream(new FileInputStream(certChainFile));
    CertificateFactory cf = CertificateFactory.getInstance("X.509");
      throw new RuntimeException(e);
      X509Certificate cert = (X509Certificate) cf.generateCertificate(in);
    tmpFile.deleteOnExit();
  public static void installConscryptIfAvailable() {
    SSLContext context = SSLContext.getInstance("TLS", provider);
    }
import java.util.ArrayList;
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
import javax.net.ssl.SSLContext;
   */
                                                          File certChainFile) throws Exception {
      return new InetSocketAddress(inetAddress, port);
    return tmpFile;
 * Unless required by applicable law or agreed to in writing, software
import java.security.cert.X509Certificate;
    context.init(null, trustManagerFactory.getTrustManagers(), null);
      for (InetSocketAddress orig: originalSockAddr) {

    try {

  /**
  private TestUtils() {}
import javax.security.auth.x500.X500Principal;
      return new InetSocketAddress(inetAddress, originalSockAddr.getPort());
      }
    } catch (Throwable t) {
  /**
      os.flush();
    ks.load(null, null);
        os.write(b);
   */
  public static SSLSocketFactory newSslSocketFactoryForCa(Provider provider,
import java.util.List;
 */
        addresses.add(new InetSocketAddress(inetAddress, orig.getPort()));
import javax.net.ssl.TrustManagerFactory;
import java.security.Provider;
  public static X509Certificate loadX509Cert(String fileName)
   */
  }
      while ((b = in.read()) != -1) {
      provider = ConscryptLoader.newProvider();
      inetAddress = InetAddress.getByAddress(TEST_SERVER_HOST, inetAddress.getAddress());
import java.security.Security;
import java.io.FileOutputStream;
  /**
  }
import io.grpc.testing.TlsTesting;
    if (!ConscryptLoader.isPresent()) {
    }
   * Loads an X.509 certificate from the classpath resources in src/main/resources/certs.
/**
 * limitations under the License.
      inetAddress = InetAddress.getByAddress(TEST_SERVER_HOST, inetAddress.getAddress());
    String osArch = System.getProperty("os.arch", "");
      int b;
   * Creates a new list of {@link InetSocketAddress} on localhost that overrides the host with
  }
    InputStream in = new BufferedInputStream(TlsTesting.loadCert(name));
  }
    } finally {
   * providers is static, this method does nothing if the provider is not available or succeeded
        conscryptInstallAttempted = true;
    KeyStore ks = KeyStore.getInstance(KeyStore.getDefaultType());

 *
import java.io.OutputStream;
import java.net.UnknownHostException;
      return;
    conscryptInstallAttempted = true;
import com.google.common.base.Throwables;
      throw new RuntimeException(e);

      in.close();
    // Conscrypt-based I/O (like used in OkHttp) breaks on Windows.
   * Add Conscrypt to the list of security providers, if it is available. If it appears to be
import java.io.IOException;
import io.grpc.internal.ConscryptLoader;
    // https://github.com/google/conscrypt/issues/444
    File tmpFile = File.createTempFile(name, "");
      conscryptInstallAttempted = true;
   * filesystem.
   * Saves a file from the classpath resources in src/main/resources/certs as a file on the
    // Concrypt native libraries are not available for ARM architectures.
package io.grpc.internal.testing;
        return;
 *
    }
      conscryptInstallAttempted = true;
   * @param fileName  name of a file in src/main/resources/certs.
/*
  public static File loadCert(String name) throws IOException {
    }
import java.security.cert.CertificateFactory;
import java.io.File;
    }
      return;
import java.net.InetSocketAddress;
  /**
      inetAddress = InetAddress.getByAddress(TEST_SERVER_HOST, inetAddress.getAddress());
import java.io.BufferedInputStream;

      return;
 * Copyright 2014 The gRPC Authors
 */
  }
      ks.setCertificateEntry(principal.getName("RFC2253"), cert);
    }
    if (osArch.startsWith("aarch") || osArch.startsWith("arm")) {
    } catch (UnknownHostException e) {
    if (conscryptInstallAttempted) {
    InputStream in = TlsTesting.loadCert(fileName);
    if (System.mapLibraryName("test").endsWith(".dll")) {
   * {@link #TEST_SERVER_HOST}.
      return addresses;

 * you may not use this file except in compliance with the License.
   * Creates a new {@link InetSocketAddress} on localhost that overrides the host with
    try {
      return;
          && root.getMessage().contains("GLIBC_2.14")) {
    }
    Provider provider;
      InetAddress inetAddress = InetAddress.getByName("localhost");
    } finally {
      }
    try {
    // Set up trust manager factory to use our key store.
import java.io.InputStream;
  public static InetSocketAddress testServerAddress(String host, int port) {

      in.close();
import javax.net.ssl.SSLSocketFactory;
import java.net.InetAddress;
  /**
   */
   * Creates a new {@link InetSocketAddress} that overrides the host with {@link #TEST_SERVER_HOST}.
    try {
      List<InetSocketAddress> addresses = new ArrayList<>();
    }
   * previously.
import java.io.FileInputStream;
      X500Principal principal = cert.getSubjectX500Principal();
    CertificateFactory cf = CertificateFactory.getInstance("X.509");
   * available but fails to load, this method will throw an exception. Since the list of security
   */

 * See the License for the specific language governing permissions and
  private static boolean conscryptInstallAttempted;

public class TestUtils {

   * @param name  name of a file in src/main/resources/certs.
    }
    }

      InetAddress inetAddress = InetAddress.getByName("localhost");
      throw new RuntimeException("Could not create Conscrypt provider", t);
   *
import java.security.cert.CertificateException;
  /**
  /**
    } catch (UnknownHostException e) {
  public static final String TEST_SERVER_HOST = "foo.test.google.fr";
      throws CertificateException, IOException {
   *
 * You may obtain a copy of the License at
    } finally {
    trustManagerFactory.init(ks);

}
  public static InetSocketAddress testServerAddress(InetSocketAddress originalSockAddr) {
   * Creates an SSLSocketFactory which contains {@code certChainFile} as its only root certificate.
    } catch (UnknownHostException e) {
      }
      os.close();
      conscryptInstallAttempted = true;
  public static List<InetSocketAddress> testServerAddresses(InetSocketAddress... originalSockAddr) {
      InetAddress inetAddress = InetAddress.getByName(host);
    return context.getSocketFactory();
    Security.addProvider(provider);
    TrustManagerFactory trustManagerFactory =
      throw new RuntimeException(e);
   */
