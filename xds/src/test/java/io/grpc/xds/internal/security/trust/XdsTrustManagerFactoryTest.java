  public void constructorRootCert_nonStaticContext_throwsException()
        .setTrustedCa(
            "google.com", ImmutableList.of(x509Cert, anotherCert)), staticValidationContext, false);
    X509Certificate[] acceptedIssuers = xdsX509TrustManager.getAcceptedIssuers();
    XdsX509TrustManager xdsX509TrustManager = (XdsX509TrustManager) myTm;
    CertificateValidationContext.Builder builder = CertificateValidationContext.newBuilder();
 * See the License for the specific language governing permissions and
          .hasMessageThat()
            DataSource.newBuilder().setFilename(TestUtils.loadCert(CA_PEM_FILE).getAbsolutePath()))
    XdsX509TrustManager xdsX509TrustManager = (XdsX509TrustManager) factory.getTrustManagers()[0];
    XdsTrustManagerFactory factory = new XdsTrustManagerFactory(ImmutableMap

  @Test
          .contains("unable to find valid certification path to requested target");
  }
  }
import io.grpc.testing.TlsTesting;
        .isEqualTo(CertificateUtils.toX509Certificates(TlsTesting.loadCert(CA_PEM_FILE))[0]);
    XdsTrustManagerFactory factory =
    assertThat(myTm).isInstanceOf(XdsX509TrustManager.class);
      assertThat(expected)
  }
    TrustManager myTm = tms[0];
  }
        .build();
import java.security.cert.CertStoreException;
 *
  public void checkServerTrusted_goodCert()
/** Unit tests for {@link XdsTrustManagerFactory}. */
        new XdsTrustManagerFactory(new X509Certificate[]{x509Cert}, staticValidationContext, false);
  @Test
    XdsX509TrustManager xdsX509TrustManager = (XdsX509TrustManager) myTm;

    XdsX509TrustManager xdsX509TrustManager = (XdsX509TrustManager) factory.getTrustManagers()[0];
    } catch (CertificateException expected) {
    } catch (CertificateException expected) {
  @Test
    assertThat(tms).isNotNull();
    assertThat(xdsX509TrustManager.getAcceptedIssuers()).hasLength(2);

 * Unless required by applicable law or agreed to in writing, software
    } catch (CertificateException expected) {
    TrustManager myTm = tms[0];
package io.grpc.xds.internal.security.trust;
    // Single domain and single cert
import io.envoyproxy.envoy.config.core.v3.DataSource;
  }
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
      xdsX509TrustManager.checkServerTrusted(serverChain, "RSA");
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
      Assert.fail("no exception thrown");
    assertThat(factory).isNotNull();
import static com.google.common.truth.Truth.assertThat;
    X509Certificate x509Cert = TestUtils.loadX509Cert(CA_PEM_FILE);
        .isEqualTo("CN=testca,O=Internet Widgits Pty Ltd,ST=Some-State,C=AU");
          builder.addMatchSubjectAltNames(StringMatcher.newBuilder().setExact(san));
        "san2");
        .isEqualTo("CN=testca,O=Internet Widgits Pty Ltd,ST=Some-State,C=AU");
    }

        new XdsTrustManagerFactory(getCertContextFromPathAsInlineBytes(CA_PEM_FILE));
    assertThat(xdsX509TrustManager.getAcceptedIssuers()[0].getIssuerX500Principal().getName())
    TrustManager myTm = tms[0];
          .hasMessageThat()
    X509Certificate[] serverChain =
import org.junit.runners.JUnit4;
    XdsTrustManagerFactory factory =
 * you may not use this file except in compliance with the License.
    XdsTrustManagerFactory factory =
  public void checkClientTrusted_badCert_throwsException()


    X509Certificate caCert = acceptedIssuers[0];
    assertThat(caCert)
import java.io.IOException;
  public void constructor_fromFile() throws CertificateException, IOException, CertStoreException {
          .contains("unable to find valid certification path to requested target");
    XdsX509TrustManager xdsX509TrustManager = (XdsX509TrustManager) factory.getTrustManagers()[0];

    assertThat(acceptedIssuers).isNotNull();
import java.security.cert.CertificateException;
      String pemFilePath) throws IOException, CertificateException {
    XdsTrustManagerFactory factory =
    XdsTrustManagerFactory factory =
 * Licensed under the Apache License, Version 2.0 (the "License");
    TrustManager[] tms = factory.getTrustManagers();
    // Multiple domains and multiple certs for one of it
        new XdsTrustManagerFactory(new X509Certificate[]{x509Cert}, staticValidationContext, false);
      @SuppressWarnings("deprecation")
      xdsX509TrustManager.checkClientTrusted(clientChain, "RSA");
  private static final CertificateValidationContext getCertContextFromPath(String pemFilePath)
      xdsX509TrustManager.checkServerTrusted(serverChain, "RSA");
    XdsX509TrustManager xdsX509TrustManager = (XdsX509TrustManager) factory.getTrustManagers()[0];

        CertificateUtils.toX509Certificates(TlsTesting.loadCert(BAD_SERVER_PEM_FILE));
        new XdsTrustManagerFactory(getCertContextFromPath(CA_PEM_FILE));
  @Test
    }
import com.google.protobuf.ByteString;
  }
      throws CertificateException, IOException, CertStoreException {
 * Copyright 2019 The gRPC Authors
        new XdsTrustManagerFactory(getCertContextFromPath(CA_PEM_FILE));
    return builder.build();
      throws CertificateException, IOException, CertStoreException {
      throws CertificateException, IOException, CertStoreException {
  public void checkClientTrusted_goodCert()

  public void constructor_fromSpiffeTrustMap()
  }
      assertThat(expected)
  @Test
    X509Certificate caCert = acceptedIssuers[0];
    xdsX509TrustManager = (XdsX509TrustManager) myTm;
      new XdsTrustManagerFactory(
    xdsX509TrustManager.checkServerTrusted(serverChain, "RSA");
        .setTrustedCa(
    assertThat(myTm).isInstanceOf(XdsX509TrustManager.class);
    assertThat(xdsX509TrustManager.getAcceptedIssuers()).isNotNull();
  @Test
      throws CertificateException, IOException, CertStoreException {
    X509Certificate x509Cert = TestUtils.loadX509Cert(pemFilePath);
    tms = factory.getTrustManagers();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        new XdsTrustManagerFactory(getCertContextFromPath(CA_PEM_FILE));
              new X509Certificate[] {x509Cert}, getCertContextFromPath(CA_PEM_FILE), false);
    XdsTrustManagerFactory factory =
      throws CertificateException, IOException, CertStoreException {
    assertThat(myTm).isInstanceOf(XdsX509TrustManager.class);
      Assert.fail("no exception thrown");
    CertificateValidationContext certValidationContext = CertificateValidationContext.newBuilder()
    TrustManager[] tms = factory.getTrustManagers();
      throws CertificateException, IOException, CertStoreException {
    X509Certificate[] serverChain =
  public void constructorRootCert_checkClientTrusted_throwsException()
 *
        new XdsTrustManagerFactory(new X509Certificate[]{x509Cert}, staticValidationContext, false);
    X509Certificate caCert = acceptedIssuers[0];
        .isEqualTo(CertificateUtils.toX509Certificates(TlsTesting.loadCert(CA_PEM_FILE))[0]);
    X509Certificate[] serverChain =
    xdsX509TrustManager.checkServerTrusted(serverChain, "RSA");
  private static final CertificateValidationContext buildStaticValidationContext(

  @Test
    XdsX509TrustManager xdsX509TrustManager = (XdsX509TrustManager) myTm;
import javax.net.ssl.TrustManager;
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(BAD_CLIENT_PEM_FILE));
        new XdsTrustManagerFactory(getCertContextFromPath(CA_PEM_FILE));
      CertificateValidationContext.Builder unused =
    try {
    assertThat(acceptedIssuers).hasLength(1);
    TrustManager myTm = tms[0];
    assertThat(factory).isNotNull();
  @Test
 */
    assertThat(acceptedIssuers).hasLength(1);

    X509Certificate[] acceptedIssuers = xdsX509TrustManager.getAcceptedIssuers();
    X509Certificate[] clientChain =
import org.junit.runner.RunWith;
    X509Certificate x509Cert = TestUtils.loadX509Cert(CA_PEM_FILE);
        new XdsTrustManagerFactory(new X509Certificate[] {x509Cert}, certValidationContext, false);
    XdsX509TrustManager xdsX509TrustManager = (XdsX509TrustManager) myTm;
      Assert.fail("no exception thrown");
  }
import org.junit.Test;
/*
      throws IOException {
  }
        .build();
  @Test
  public void constructorRootCert_nonStaticContext_systemRootCerts_valid()
    CertificateValidationContext staticValidationContext = buildStaticValidationContext("san1",
    XdsTrustManagerFactory factory =
    for (String san : verifySans) {
  public void constructorRootCert_checkServerTrusted()

    X509Certificate x509Cert = TestUtils.loadX509Cert(CA_PEM_FILE);
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
        .setSystemRootCerts(CertificateValidationContext.SystemRootCerts.getDefaultInstance())
    XdsX509TrustManager xdsX509TrustManager = (XdsX509TrustManager) factory.getTrustManagers()[0];
    } catch (IllegalArgumentException expected) {
        .isEqualTo(CertificateUtils.toX509Certificates(TlsTesting.loadCert(CA_PEM_FILE))[0]);
    assertThat(caCert)
    assertThat(tms).hasLength(1);
        .of("example.com", ImmutableList.of(x509Cert)), staticValidationContext, false);
public class XdsTrustManagerFactoryTest {
      throws CertificateException, IOException, CertStoreException {
  }
    TrustManager[] tms = factory.getTrustManagers();
    assertThat(myTm).isInstanceOf(XdsX509TrustManager.class);
          .contains("Peer certificate SAN check failed");
    assertThat(xdsX509TrustManager.getAcceptedIssuers()).hasLength(1);
      assertThat(expected)
        "san2");


    return CertificateValidationContext.newBuilder()
  public void checkServerTrusted_badCert_throwsException()
    try {
        new XdsTrustManagerFactory(new X509Certificate[]{x509Cert}, staticValidationContext, false);
    assertThat(tms).isNotNull();
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CA_PEM_FILE;
}

        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    xdsX509TrustManager.checkClientTrusted(clientChain, "RSA");
    TrustManager[] tms = factory.getTrustManagers();
      xdsX509TrustManager.checkClientTrusted(clientChain, "RSA");
  private static final CertificateValidationContext getCertContextFromPathAsInlineBytes(
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.BAD_SERVER_PEM_FILE;
    XdsTrustManagerFactory factory =
    assertThat(myTm).isInstanceOf(XdsX509TrustManager.class);
    try {
  public void constructor_fromRootCert()
    assertThat(tms).isNotNull();
    assertThat(caCert)
      assertThat(expected)
import io.envoyproxy.envoy.type.matcher.v3.StringMatcher;
    assertThat(acceptedIssuers).isNotNull();
  /** constructs CertificateValidationContext from the resources file-path. */
import com.google.common.collect.ImmutableMap;
  @Test
      throws CertificateException, IOException, CertStoreException {
  @Test
  }
 * limitations under the License.
      throws CertificateException, IOException, CertStoreException {
    XdsTrustManagerFactory factory =
      Assert.fail("no exception thrown");
  public void constructorRootCert_checkServerTrusted_throwsException()
    CertificateValidationContext staticValidationContext = buildStaticValidationContext("san1",
        .isEqualTo("CN=testca,O=Internet Widgits Pty Ltd,ST=Some-State,C=AU");
    assertThat(factory).isNotNull();
  }

    CertificateValidationContext staticValidationContext = buildStaticValidationContext("san1",
    CertificateValidationContext staticValidationContext = buildStaticValidationContext("san1",
          .hasMessageThat()
  }
  }
            DataSource.newBuilder().setInlineBytes(ByteString.copyFrom(x509Cert.getEncoded())))
    assertThat(factory).isNotNull();
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_PEM_FILE;
          .contains("Peer certificate SAN check failed");
    }
      throws CertificateException, IOException, CertStoreException {
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_PEM_FILE;
    assertThat(tms).hasLength(1);
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(CLIENT_PEM_FILE));
          .hasMessageThat()
    X509Certificate[] clientChain =
    assertThat(tms).isNotNull();
          String... verifySans) {
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.BAD_CLIENT_PEM_FILE;
  }
    assertThat(factory).isNotNull();
  }
        "san2");
      throws CertificateException, IOException, CertStoreException {
  public void constructor_fromInlineBytes()
              .hasMessageThat()
    X509Certificate anotherCert = TestUtils.loadX509Cert(CLIENT_PEM_FILE);
    X509Certificate x509Cert = TestUtils.loadX509Cert(CA_PEM_FILE);
import com.google.common.collect.ImmutableList;
@RunWith(JUnit4.class)
        new XdsTrustManagerFactory(getCertContextFromPath(CA_PEM_FILE));
    assertThat(acceptedIssuers).hasLength(1);
    CertificateValidationContext staticValidationContext = buildStaticValidationContext("san1",
        .setTrustedCa(
 * You may obtain a copy of the License at
    return CertificateValidationContext.newBuilder()
    assertThat(acceptedIssuers).isNotNull();
import org.junit.Assert;
    try {
    assertThat(tms).hasLength(1);
              .contains("only static certificateValidationContext expected");
    X509Certificate[] serverChain =
      assertThat(expected)
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.internal.testing.TestUtils;
    try {
      Assert.fail("no exception thrown");
    assertThat(xdsX509TrustManager.getAcceptedIssuers()[1].getIssuerX500Principal().getName())
    assertThat(tms).hasLength(1);
    assertThat(xdsX509TrustManager.getAcceptedIssuers()[0].getIssuerX500Principal().getName())
    }
    XdsX509TrustManager xdsX509TrustManager = (XdsX509TrustManager) factory.getTrustManagers()[0];
    X509Certificate[] clientChain =
    XdsX509TrustManager xdsX509TrustManager = (XdsX509TrustManager) factory.getTrustManagers()[0];
    }
    assertThat(tms).hasLength(1);
    X509Certificate[] acceptedIssuers = xdsX509TrustManager.getAcceptedIssuers();
    X509Certificate x509Cert = TestUtils.loadX509Cert(CA_PEM_FILE);
  @Test
    } catch (CertificateException expected) {
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
        "waterzooi.test.google.be");
    factory = new XdsTrustManagerFactory(ImmutableMap
    X509Certificate x509Cert = TestUtils.loadX509Cert(CA_PEM_FILE);
    assertThat(tms).isNotNull();
          throws CertificateException, IOException, CertStoreException {

    X509Certificate x509Cert = TestUtils.loadX509Cert(CA_PEM_FILE);
            DataSource.newBuilder().setFilename(TestUtils.loadCert(pemFilePath).getAbsolutePath()))
  @Test


        .of("example.com", ImmutableList.of(x509Cert),
    XdsTrustManagerFactory factory =
    myTm = tms[0];
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;

    }
  /** constructs CertificateValidationContext from pemFilePath and sets contents as inline-bytes. */
        .build();
        "san2");
import java.security.cert.X509Certificate;
    assertThat(xdsX509TrustManager.getAcceptedIssuers()).isNotNull();
    XdsTrustManagerFactory unused =
