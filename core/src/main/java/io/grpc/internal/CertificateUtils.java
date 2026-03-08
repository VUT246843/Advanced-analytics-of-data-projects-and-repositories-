import java.security.cert.CertificateException;
      // Shouldn't really happen, as we're not loading any data.

 * Contains certificate/key PEM file utility method(s) for internal usage.
            TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());

  /**
  }
      throw new GeneralSecurityException(ex);
import javax.net.ssl.TrustManagerFactory;
 * limitations under the License.
 */
    }

    CertificateFactory factory = CertificateFactory.getInstance("X.509");
 *
   * Creates X509TrustManagers using the provided input stream of CA certs.
    } catch (ClassNotFoundException e) {
  private static final Class<?> x509ExtendedTrustManagerClass;
/*
    X509Certificate[] certs = CertificateUtils.getX509Certificates(rootCerts);
import java.io.InputStream;
    if (x509ExtendedTrustManagerClass != null) {
}
  public static X509TrustManager getX509ExtendedTrustManager(List<TrustManager> trustManagers) {
import javax.net.ssl.TrustManager;
import java.security.cert.X509Certificate;
import java.security.cert.CertificateFactory;
        if (x509ExtendedTrustManagerClass.isInstance(trustManager)) {
import javax.security.auth.x500.X500Principal;
          throws CertificateException {
      ks.setCertificateEntry(principal.getName("RFC2253"), cert);
  }
    try {
import java.security.KeyStore;
 * you may not use this file except in compliance with the License.
   */

  static {
/**
  private static X509Certificate[] getX509Certificates(InputStream inputStream)

 * distributed under the License is distributed on an "AS IS" BASIS,
  }
 */
   */
      x509ExtendedTrustManagerClass1 = null;
    try {
    return null;
          return (X509TrustManager) trustManager;
   * Creates X509TrustManagers using the provided CA certs.
    return trustManagerFactory.getTrustManagers();
      return CertificateUtils.createTrustManager(rootCertsStream);
    }
    try {
    TrustManagerFactory trustManagerFactory =

    x509ExtendedTrustManagerClass = x509ExtendedTrustManagerClass1;
package io.grpc.internal;
import java.io.ByteArrayInputStream;
 *     http://www.apache.org/licenses/LICENSE-2.0
public final class CertificateUtils {
  /**
  }

    }
 *
      GrpcUtil.closeQuietly(rootCertsStream);
      ks.load(null, null);
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
  public static TrustManager[] createTrustManager(byte[] rootCerts)
    }
import java.security.cert.Certificate;

      // Will disallow per-rpc authority override via call option.
      x509ExtendedTrustManagerClass1 = Class.forName("javax.net.ssl.X509ExtendedTrustManager");
  }
  public static TrustManager[] createTrustManager(InputStream rootCerts)
      throws GeneralSecurityException {
          throws GeneralSecurityException {
import java.util.Collection;
import java.io.IOException;
    Class<?> x509ExtendedTrustManagerClass1;
        }
import java.util.List;
import javax.net.ssl.X509TrustManager;
    return certs.toArray(new X509Certificate[0]);
    } catch (IOException ex) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      for (TrustManager trustManager : trustManagers) {

    }
    } finally {
    trustManagerFactory.init(ks);
    InputStream rootCertsStream = new ByteArrayInputStream(rootCerts);
      }
 *
 * Copyright 2024 The gRPC Authors
      X500Principal principal = cert.getSubjectX500Principal();
 * Unless required by applicable law or agreed to in writing, software
    Collection<? extends Certificate> certs = factory.generateCertificates(inputStream);
import java.security.GeneralSecurityException;
    for (X509Certificate cert : certs) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    KeyStore ks = KeyStore.getInstance(KeyStore.getDefaultType());
