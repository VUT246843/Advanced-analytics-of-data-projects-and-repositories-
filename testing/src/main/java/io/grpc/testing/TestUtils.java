      ciphersMinusGcm.add(cipher);
 * Unless required by applicable law or agreed to in writing, software
    return context.getSocketFactory();
  @Deprecated
import java.io.IOException;
      ciphers = SSLContext.getDefault().getDefaultSSLParameters().getCipherSuites();

  public static X509Certificate loadX509Cert(String fileName)
import javax.net.ssl.TrustManagerFactory;
}
 * distributed under the License is distributed on an "AS IS" BASIS,
 *

   */

    }
   * @deprecated Not for public use
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import javax.net.ssl.SSLContext;
  }
import java.util.concurrent.atomic.AtomicReference;
 * Common utility functions useful for writing tests.
 * you may not use this file except in compliance with the License.
      X500Principal principal = cert.getSubjectX500Principal();
 *


  /**
import java.security.KeyStore;
    }
    for (String cipher : ciphers) {
import java.security.Provider;
      return (X509Certificate) cf.generateCertificate(in);
 * Licensed under the Apache License, Version 2.0 (the "License");
/*
    ks.load(null, null);
  /**
import java.security.cert.CertificateException;
  public static ServerInterceptor recordRequestHeadersInterceptor(
      @Override
  @Deprecated
import io.grpc.ServerInterceptor;
    }
import java.io.BufferedInputStream;
  @Deprecated
   *
import io.grpc.ServerCallHandler;
      in.close();
   * available or because they are fast. There is no requirement that they provide confidentiality
    String[] ciphers;
    trustManagerFactory.init(ks);
  }
   * @deprecated Not for public use
   * Capture the request headers from a client. Useful for testing metadata propagation.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1791")
      in.close();
    // Set up trust manager factory to use our key store.
   * Returns the ciphers preferred to use during tests. They may be chosen because they are widely
   */
  /**
import io.grpc.ServerCall;
import java.security.cert.X509Certificate;
  }
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
package io.grpc.testing;
  public static List<String> preferredTestCiphers() {
          Metadata requestHeaders,
 * limitations under the License.
import javax.net.ssl.SSLSocketFactory;
   */
  public static SSLSocketFactory newSslSocketFactoryForCa(Provider provider,
    CertificateFactory cf = CertificateFactory.getInstance("X.509");
      ks.setCertificateEntry(principal.getName("RFC2253"), cert);
public class TestUtils {
 *     http://www.apache.org/licenses/LICENSE-2.0
    List<String> ciphersMinusGcm = new ArrayList<>();
      X509Certificate cert = (X509Certificate) cf.generateCertificate(in);
    };
 * You may obtain a copy of the License at
import java.io.InputStream;
    BufferedInputStream in = new BufferedInputStream(new FileInputStream(certChainFile));
      if (cipher.contains("_GCM_")) {
   * @deprecated Not for public use
          ServerCall<ReqT, RespT> call,
import java.util.List;
    } finally {
   *
import javax.security.auth.x500.X500Principal;
      File certChainFile) throws Exception {
   *
    SSLContext context = SSLContext.getInstance("TLS", provider);
 * Copyright 2014 The gRPC Authors
import java.util.Collections;
          ServerCallHandler<ReqT, RespT> next) {
    try {
      }
 */
   * or integrity.
      final AtomicReference<Metadata> headersCapture) {
    }

        headersCapture.set(requestHeaders);
    TrustManagerFactory trustManagerFactory =
 * See the License for the specific language governing permissions and
      }
    CertificateFactory cf = CertificateFactory.getInstance("X.509");

    KeyStore ks = KeyStore.getInstance(KeyStore.getDefaultType());
   * @param fileName  name of a file in src/main/resources/certs.
  /**
      // The GCM implementation in Java is _very_ slow (~1 MB/s)
    return new ServerInterceptor() {
    } finally {
  private TestUtils() {}
  }
/**
        return next.startCall(call, requestHeaders);
   * Creates an SSLSocketFactory which contains {@code certChainFile} as its only root certificate.
   * Loads an X.509 certificate from the classpath resources in src/main/resources/certs.

   */
    context.init(null, trustManagerFactory.getTrustManagers(), null);
    try {
import java.security.cert.CertificateFactory;
        continue;
        TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
import java.security.NoSuchAlgorithmException;
 *
      throw new RuntimeException(ex);
import java.io.FileInputStream;
   *
    try {
      throws CertificateException, IOException {
import java.io.File;
import io.grpc.ExperimentalApi;
    InputStream in = TestUtils.class.getResourceAsStream("/certs/" + fileName);
 */
    return Collections.unmodifiableList(ciphersMinusGcm);
    } catch (NoSuchAlgorithmException ex) {
import io.grpc.Metadata;
import java.util.ArrayList;

