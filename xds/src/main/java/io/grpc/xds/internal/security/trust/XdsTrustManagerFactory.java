  }
    }
    checkNotNull(spiffeTrustMapFile, "spiffeTrustMapFile");
  @VisibleForTesting
 *
        false);
        certs, certificateValidationContext, autoSniSanValidation);
  private XdsTrustManagerFactory(
    this(certs, staticCertificateValidationContext, true, autoSniSanValidation);
      throws CertStoreException {
      throws CertStoreException {
    return new XdsX509TrustManager(certContext, createTrustManager(certs), autoSniSanValidation);

      logger.log(Level.SEVERE, "createX509TrustManager", e);
    }
import io.envoyproxy.envoy.config.core.v3.DataSource.SpecifierCase;
      delegates.put(entry.getKey(), createTrustManager(
          X509Certificate[] certs, CertificateValidationContext staticCertificateValidationContext,
      X509Certificate[] certs,
 *
    } catch (NoSuchAlgorithmException | KeyStoreException | IOException | CertificateException e) {
      boolean validationContextIsStatic,

    if (validationContextIsStatic) {
/*
      CertificateValidationContext certificateValidationContext,
  @Override
          certificateValidationContext.getTrustedCa().getInlineBytes().newInput()) {
import java.util.logging.Logger;

 * Unless required by applicable law or agreed to in writing, software
          certificateValidationContext == null || !certificateValidationContext.hasTrustedCa()
  public XdsTrustManagerFactory(CertificateValidationContext certificateValidationContext)
      throws CertificateException, IOException {
          certificateValidationContext == null || !certificateValidationContext.hasTrustedCa(),
      Map<String, List<X509Certificate>> spiffeTrustMap,
import java.util.List;
      CertificateValidationContext certContext, boolean autoSniSanValidation)
          || certificateValidationContext.hasSystemRootCerts(),
import java.security.NoSuchAlgorithmException;
          myDelegate = (X509ExtendedTrustManager) tm;
        i++;
  protected void engineInit(ManagerFactoryParameters managerFactoryParameters) throws Exception {
        }

package io.grpc.xds.internal.security.trust;
      // perform a load to initialize KeyStore
          "only static certificateValidationContext expected");
    throw new UnsupportedOperationException();
    throw new UnsupportedOperationException();
 * Licensed under the Apache License, Version 2.0 (the "License");
      checkArgument(
  private static X509Certificate[] getTrustedCaFromCertContext(
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          "only static certificateValidationContext expected");
import java.security.cert.X509Certificate;
        false,
      X509Certificate[] certs, CertificateValidationContext certContext,
 * limitations under the License.
}
import java.io.InputStream;
    }
import javax.net.ssl.X509ExtendedTrustManager;
      throws CertStoreException {
    } else if (specifierCase == SpecifierCase.INLINE_BYTES) {
      checkArgument(
        ks.setCertificateEntry("alias" + i, cert);
  @VisibleForTesting
/**
import java.io.IOException;
import static com.google.common.base.Preconditions.checkState;
      throw new IllegalArgumentException("Not supported: " + specifierCase);
  /** Constructor constructs from a {@link CertificateValidationContext}. */
  }
  }
    return new TrustManager[] {xdsX509TrustManager};
public final class XdsTrustManagerFactory extends SimpleTrustManagerFactory {

import java.util.logging.Level;
      xdsX509TrustManager = createX509TrustManager(
import java.security.KeyStoreException;
    } else {
  }
      int i = 1;
 */
  public XdsTrustManagerFactory(
    if (specifierCase == SpecifierCase.FILENAME) {
import java.io.File;
      for (TrustManager tm : tms) {
import io.netty.handler.ssl.util.SimpleTrustManagerFactory;
    if (myDelegate == null) {


      throw new CertStoreException("Native X509 TrustManager not found.");
    X509ExtendedTrustManager myDelegate = null;
    TrustManagerFactory tmf = null;
      String certsFile = certificateValidationContext.getTrustedCa().getFilename();
      boolean autoSniSanValidation)
        if (tm instanceof X509ExtendedTrustManager) {
import static com.google.common.base.Preconditions.checkArgument;
    }
    final SpecifierCase specifierCase =
      boolean validationContextIsStatic,
import java.security.cert.CertStoreException;
  @Override
    Map<String, X509ExtendedTrustManager> delegates = new HashMap<>();
      try (InputStream is =
      ks.load(/* stream= */ null, /* password= */ null);
  }
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
  protected TrustManager[] engineGetTrustManagers() {
  }
        certificateValidationContext.getTrustedCa().getSpecifierCase();
  @Override
  static XdsX509TrustManager createX509TrustManager(
    return new XdsX509TrustManager(certContext, delegates, autoSniSanValidation);
      }
      KeyStore ks = KeyStore.getInstance("PKCS12");
      for (X509Certificate cert : certs) {

import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
      tmf = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
          "trustedCa.file-name in certificateValidationContext cannot be empty");
 *
      CertificateValidationContext certificateValidationContext,
 * You may obtain a copy of the License at
      throws CertStoreException {

  }
      throws CertStoreException {
  }
        // note: alias lookup uses toLowerCase(Locale.ENGLISH)
        certificateValidationContext,
import javax.net.ssl.TrustManager;
  }
      }
        return CertificateUtils.toX509Certificates(is);
import static com.google.common.base.Preconditions.checkNotNull;
    try {
    xdsX509TrustManager = createX509TrustManager(
  protected void engineInit(KeyStore keyStore) throws Exception {
 * See the License for the specific language governing permissions and
          !Strings.isNullOrEmpty(certsFile),
 * Copyright 2019 The gRPC Authors
    }
 * you may not use this file except in compliance with the License.
import javax.net.ssl.TrustManagerFactory;
    }
  public XdsTrustManagerFactory(Map<String, List<X509Certificate>> spiffeTrustMap,
import com.google.common.annotations.VisibleForTesting;
      tmf.init(ks);
        getTrustedCaFromCertContext(certificateValidationContext),
  }
    if (tms != null) {

      CertificateValidationContext staticCertificateValidationContext, boolean autoSniSanValidation)
      throw new CertStoreException(e);

    if (validationContextIsStatic) {
import java.util.HashMap;
  static XdsX509TrustManager createX509TrustManager(
      return CertificateUtils.toX509Certificates(new File(certsFile));
  private static final Logger logger = Logger.getLogger(XdsTrustManagerFactory.class.getName());

import javax.net.ssl.ManagerFactoryParameters;
          boolean autoSniSanValidation) throws CertStoreException {
    return myDelegate;

        // so our alias needs to be all lower-case and unique
      throws CertificateException, IOException, CertStoreException {


      CertificateValidationContext certificateValidationContext)
    this(
    for (Map.Entry<String, List<X509Certificate>> entry:spiffeTrustMapFile.entrySet()) {
 *     http://www.apache.org/licenses/LICENSE-2.0
 */

  private XdsTrustManagerFactory(
          spiffeTrustMap, certificateValidationContext, autoSniSanValidation);
    TrustManager[] tms = tmf.getTrustManagers();
  private XdsX509TrustManager xdsX509TrustManager;
 * Factory class used to provide a {@link XdsX509TrustManager} for trust and SAN checks.
      Map<String, List<X509Certificate>> spiffeTrustMapFile,
    this(spiffeTrustMap, staticCertificateValidationContext, true, autoSniSanValidation);
import com.google.common.base.Strings;

  private static X509ExtendedTrustManager createTrustManager(X509Certificate[] certs)
  }
          break;
      boolean autoSniSanValidation)
      boolean autoSniSanValidation)
      checkState(
      }
import java.security.cert.CertificateException;
  }
import java.security.KeyStore;
          entry.getValue().toArray(new X509Certificate[0])));
      throws CertStoreException {
import java.util.Map;
