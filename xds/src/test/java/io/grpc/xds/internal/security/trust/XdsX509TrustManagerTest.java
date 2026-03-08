      fail("exception expected");
            .addMatchSubjectAltNames(stringMatcher1) // should contain est.Google.f
import java.util.Collection;
    List<X509Certificate> caCerts = Arrays.asList(CertificateUtils
  }
  @Test
  }
  @Test
      fail("no exception thrown");
    } catch (CertificateException expected) {
  public void checkServerTrustedSslEngineSpiffeTrustMap_missing_spiffe_id()
    } catch (CertificateException expected) {
    }
  }
    TestSslEngine sslEngine = buildTrustManagerAndGetSslEngine();

    sslEngine.setSSLParameters(sslParams);
      throws CertificateException, IOException {
    try {
  public void oneSanInPeerCertsSuffix_differentCase_expectException()
    @Override
    final String sanPattern;
    StringMatcher stringMatcher = StringMatcher.newBuilder().setExact("x.foo.com").build();
  private static class TestParam {
        StringMatcher.newBuilder()
  }
    StringMatcher stringMatcher1 = StringMatcher.newBuilder().setExact("192.168.2.3").build();
      trustManager.checkServerTrusted(badServerCert, "ECDHE_ECDSA", sslEngine);

        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
    X509Certificate[] caCerts =
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.BAD_SERVER_PEM_FILE;
  }
    verify(sslSocket, times(1)).getHandshakeSession();
        {new TestParam("*.test.google.com.au", SERVER_0_PEM_FILE, false, false)},
    X509Certificate[] certs =
            .build();
    public void setSSLParameters(SSLParameters sslParameters) {
            .setPrefix("WaterZooi.") // test.google.be
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    StringMatcher stringMatcher =
            .addMatchSubjectAltNames(stringMatcher)
  @SuppressWarnings("deprecation")

      throws CertificateException, IOException {

import com.google.common.collect.ImmutableList;

  }
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
    }
      trustManager.verifySubjectAltNameInChain(
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(testParam.certFile));
    when(mockCert.getSubjectAlternativeNames())
    StringMatcher stringMatcher =


    StringMatcher stringMatcher =
    CertificateValidationContext certContext =
@RunWith(Parameterized.class)
    }
        StringMatcher.newBuilder().setContains("est.Google.f").setIgnoreCase(true).build();
  @Test
            .build();
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
            .addMatchSubjectAltNames(stringMatcher)
        StringMatcher.newBuilder()
    //    For example, *.example.com matches test.example.com but does not match
    CertificateValidationContext certContext =
      this.ignoreCase = ignoreCase;
    X509Certificate[] certs =

    final boolean ignoreCase;
  public void oneSanInPeerCerts_substring() throws CertificateException, IOException {
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
  private TestSslSocket buildTrustManagerAndGetSslSocket()
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    CertificateValidationContext certContext =
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
    trustManager.verifySubjectAltNameInChain(certs, new ArrayList<>());
      fail("no exception thrown");
    CertificateValidationContext certContext =
  }
    try {
  }
import io.envoyproxy.envoy.type.matcher.v3.StringMatcher;
import static org.mockito.Mockito.times;

    X509Certificate[] badServerCert =

  }
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
        {new TestParam("*yft.c*m", BAD_WILDCARD_DNS_PEM_FILE, false, false)},
    trustManager.checkServerTrusted(serverCerts, "ECDHE_ECDSA", sslSocket);
import org.junit.runners.Parameterized;
      trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
        StringMatcher.newBuilder().setContains("zooi.Test.gooGle").setIgnoreCase(false).build();
        {new TestParam("", BAD_WILDCARD_DNS_PEM_FILE, false, false)},
  public void oneSanInPeerCertsVerifies_ignoreCase() throws CertificateException, IOException {
        StringMatcher.newBuilder().setSuffix(".google.be").setIgnoreCase(false).build();
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
      assertThat(expected).hasMessageThat()
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
  public void checkServerTrustedSslEngine()
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
            .setIgnoreCase(true)
    StringMatcher stringMatcher =
      assertThat(expected).hasMessageThat()
 * limitations under the License.
  @SuppressWarnings("deprecation")
        CertificateValidationContext.newBuilder()
    StringMatcher stringMatcher1 =
  public void oneSanInPeerCerts_suffixIgnoreCase() throws CertificateException, IOException {
    }
  }
  }
            .build();
            .addMatchSubjectAltNames(stringMatcher1)
        ImmutableMap.of("example.com", caCerts), null, false);
    trustManager = XdsTrustManagerFactory.createX509TrustManager(
  public void checkServerTrustedSslSocket_untrustedServer_expectException()
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
    when(mockSession.getProtocol()).thenReturn("TLSv1.2");
/**
  }
  @Test
    verify(sslSocket, times(1)).isConnected();
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(BAD_SERVER_PEM_FILE));
  @SuppressWarnings("deprecation")
    trustManager = new XdsX509TrustManager(null, mockDelegate, false);
    StringMatcher stringMatcher1 =

    CertificateValidationContext certContext =
  @Test

    } catch (CertificateException expected) {

  @SuppressWarnings("deprecation")
            .setSafeRegex(
import io.envoyproxy.envoy.type.matcher.v3.RegexMatcher;
    X509Certificate[] certs =
            .build();
  public void oneSanInPeerCerts_safeRegex() throws CertificateException, IOException {
  public void oneSanInPeerCertsVerifiesMultipleVerifySans()
  public void checkServerTrustedSslEngineSpiffeTrustMap()

  public void wildcardSanInPeerCertsSubdomainMismatch()
    this.testParam = testParam;
    assertThat(sslSocket.getSSLParameters().getEndpointIdentificationAlgorithm()).isEmpty();

  @SuppressWarnings("deprecation")
  }
    X509Certificate[] certs =
      fail("no exception thrown");
      this.sslParameters = sslParameters;
    try {
      assertThat(expected).hasMessageThat().isEqualTo("Peer certificate SAN check failed");
        {new TestParam("waterzooi.test.google.be", SERVER_1_PEM_FILE, false, true)},
    verify(sslSocket, times(1)).isConnected();
  @Test
    doReturn(true).when(sslSocket).isConnected();
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    verify(sslSocket, times(1)).getHandshakeSession();
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_SPIFFE_PEM_FILE));
    trustManager = XdsTrustManagerFactory.createX509TrustManager(caCerts,
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
  @Test
  @Test
      assertThat(expected).hasMessageThat().isEqualTo("Peer certificate SAN check failed");

    StringMatcher stringMatcher =
  public void wildcardSanInPeerCertsVerifiesMultipleVerifySans()
  @Test
      this.sanPattern = sanPattern;
        null, false);
            .addMatchSubjectAltNames(stringMatcher1)
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
            .addMatchSubjectAltNames(stringMatcher)
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
      fail("no exception thrown");
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
    sslSocket.setSSLParameters(sslParams);
  }
import org.mockito.junit.MockitoJUnit;
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
        StringMatcher.newBuilder()
  public final MockitoRule mockitoRule = MockitoJUnit.rule();
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
import static org.junit.Assert.fail;
    } catch (CertificateException expected) {
    StringMatcher stringMatcher =
            .build();

    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
    try {
 *
    trustManager.checkClientTrusted(clientCerts, "RSA");
        StringMatcher.newBuilder().setContains("zooI.Test.Google").setIgnoreCase(true).build();
    }
  public void wildcardSanInPeerCertsVerifiesMultipleVerifySans1()
    // 2. Asterisk (*) cannot match across domain name labels.
import javax.net.ssl.X509ExtendedTrustManager;
        .toX509Certificates(TlsTesting.loadCert(CA_PEM_FILE)));
    X509Certificate[] certs =
  public void oneSanInPeerCertsSubstring_differentCase_expectException()
    StringMatcher stringMatcher =
    X509Certificate[] certs =
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
        {new TestParam("*.TEST.YOUTUBE.com", SERVER_1_PEM_FILE, true, true)},
    StringMatcher stringMatcher = StringMatcher.newBuilder().setExact("foo.com").build();
      trustManager.checkServerTrusted(badServerCert, "ECDHE_ECDSA", sslSocket);
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    X509Certificate[] certs =
import static org.mockito.Mockito.verify;
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
    X509Certificate mockCert = mock(X509Certificate.class);
  }
    StringMatcher stringMatcher = StringMatcher.newBuilder().setExact("x.foo.com").build();
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
        StringMatcher.newBuilder().setSuffix(".gooGle.bE").setIgnoreCase(false).build();
        .toX509Certificates(TlsTesting.loadCert(CA_PEM_FILE)));
  }
import java.security.cert.CertStoreException;

          throws CertificateException, IOException {
    X509Certificate[] certs =
    StringMatcher stringMatcher =
  @Test
import static com.google.common.truth.Truth.assertThat;
    X509Certificate[] serverCerts =
            .build();
    doReturn(mockSession).when(sslEngine).getHandshakeSession();
  }
    @SuppressWarnings("deprecation")
    verify(sslSocket, times(1)).getHandshakeSession();
  }

  }
      return sslParameters;
import java.security.cert.X509Certificate;
    try {
    try {
  @Test
    }
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
    X509Certificate[] certs =
  @Test
    }
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
    CertificateValidationContext certContext =
      fail("no exception thrown");
        StringMatcher.newBuilder()
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_PEM_FILE;
  public void emptyArrayPeerCerts() {
  @Test
    trustManager = XdsTrustManagerFactory.createX509TrustManager(
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    CertificateValidationContext certContext =
    try {
  @Test
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
  public void oneSanInPeerCertsVerifies() throws CertificateException, IOException {

    }
            .setSafeRegex(
            .build();
            .setExact("waterzooi.test.google.be")
  public void checkServerTrustedSslSocketSpiffeTrustMap()
      throws CertificateException, IOException, CertStoreException {
        .toX509Certificates(TlsTesting.loadCert(CA_PEM_FILE)));
    trustManager = XdsTrustManagerFactory.createX509TrustManager(
  @Test

import static org.mockito.Mockito.doReturn;
    StringMatcher stringMatcher = StringMatcher.newBuilder().setExact("foo.com").build();
    CertificateValidationContext certContext =
import java.util.Arrays;
      throws CertificateException, IOException {
      trustManager.checkServerTrusted(serverCerts, "ECDHE_ECDSA", sslEngine);
            .build();
    try {
        .toX509Certificates(TlsTesting.loadCert(CA_PEM_FILE)));
  }
    try {
      throws CertificateException, IOException, CertStoreException {
  }

    } catch (CertificateException expected) {
    } catch (CertificateException expected) {
      throws CertificateException, IOException, CertStoreException {
  public void checkServerTrustedSslEngine_untrustedServer_expectException()


    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
  public void unsupportedAltNameType() throws CertificateException {
            .setExact("waterzooi.test.google.be")
    } catch (CertificateException expected) {
        StringMatcher.newBuilder()
    CertificateValidationContext certContext =
  public void oneIpAddressInPeerCertsVerifies() throws CertificateException, IOException {
  @SuppressWarnings("deprecation")
    when(mockSession.getPeerHost()).thenReturn("peer-host-from-mock");
      assertThat(expected).hasMessageThat().isEqualTo("Peer certificate SAN check failed");
    verify(sslEngine, times(1)).getHandshakeSession();
  }
      trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
  private XdsX509TrustManager trustManager;
import org.junit.Test;
import javax.net.ssl.SSLSession;
  public void oneSanInPeerCertsNotFoundException()
    X509Certificate[] serverCerts =
    CertificateValidationContext certContext =
    } catch (CertificateException certException) {
    try {

      trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
    TestSslSocket sslSocket = buildTrustManagerAndGetSslSocket();
    X509Certificate[] serverCerts =
      trustManager.checkServerTrusted(serverCerts, "ECDHE_ECDSA", sslEngine);
    List<X509Certificate> caCerts = Arrays.asList(CertificateUtils
      fail("exception expected");
          throws CertificateException, IOException {
    try {
    }
            .setIgnoreCase(false)
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
      assertThat(expected).hasMessageThat().isEqualTo("Spiffe Trust Map doesn't contain trust"
    }
    try {
    List<X509Certificate> caCerts = Arrays.asList(CertificateUtils
          throws CertificateException, IOException {
  @SuppressWarnings("deprecation")
        {new TestParam("*.test.google.fr", SERVER_1_PEM_FILE, false, true)},
  @Mock
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
      assertThat(certException).hasMessageThat().isEqualTo("Peer certificate SAN check failed");
 * Unit tests for {@link XdsX509TrustManager}.

    @Override
        StringMatcher.newBuilder()
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_0_PEM_FILE;
      throws CertificateException, IOException, CertStoreException {
        {new TestParam("*.TEST.YOUTUBE.com", SERVER_1_PEM_FILE, false, false)},
  @SuppressWarnings("deprecation")
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
        StringMatcher.newBuilder()
  @Test
    try {
  }
  }
    });
import org.junit.Rule;
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
                RegexMatcher.newBuilder().setRegex("([[:digit:]]{1,3}\\.){3}[[:digit:]]{1,3}"))
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
  @Test
      return sslParameters;
  }
  @SuppressWarnings("deprecation")
        ImmutableMap.of("foo.bar.com", caCerts), null, false);
    TestParam(String sanPattern, String certFile, boolean ignoreCase, boolean expected) {
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();

    } catch (CertificateException expected) {
  }
  }
  @Test
    trustManager.checkServerTrusted(serverCerts, "ECDHE_ECDSA", sslEngine);
            .addMatchSubjectAltNames(stringMatcher)
    CertificateValidationContext certContext =
    X509Certificate[] certs =
    @Override
  @SuppressWarnings("deprecation")
    verify(sslSocket, times(1)).isConnected();
        StringMatcher.newBuilder().setSuffix("test.youTube.Com").setIgnoreCase(true).build();
        StringMatcher.newBuilder()
  public void checkServerTrustedSslSocket()
    }
          .isEqualTo("Failed to extract SPIFFE ID from peer leaf certificate");
    public SSLParameters getSSLParameters() {
    X509Certificate[] certs =
    }
import java.io.IOException;
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
    assertThat(sslSocket.getSSLParameters().getEndpointIdentificationAlgorithm()).isEmpty();
      fail("no exception thrown");

    trustManager = XdsTrustManagerFactory.createX509TrustManager(
    @SuppressWarnings("deprecation")
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
            .setExact("waterZooi.test.Google.be")
import io.grpc.testing.TlsTesting;
                RegexMatcher.newBuilder().setRegex("water[[:alpha:]]{2}ooi\\.test\\.google\\.be"))
  @SuppressWarnings("deprecation")
    CertificateValidationContext certContext =
      assertThat(expected).hasMessageThat().isEqualTo("Peer certificate SAN check failed");
    sslParams.setEndpointIdentificationAlgorithm("HTTPS");
      fail("no exception thrown");
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
}
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    X509Certificate[] certs =
    StringMatcher stringMatcher1 = StringMatcher.newBuilder().setExact("192.168.1.3").build();
 * Unless required by applicable law or agreed to in writing, software
    CertificateValidationContext certContext =
    CertificateValidationContext certContext =
            .setIgnoreCase(false)
            .addMatchSubjectAltNames(stringMatcher)
    final String certFile;
    //    sub.test.example.com.
                RegexMatcher.newBuilder().setRegex("water[[:alpha:]]{1}ooi\\.test\\.google\\.be"))
  }
      fail("no exception thrown");
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
    } catch (CertificateException expected) {
            .setExact(testParam.sanPattern)
    X509Certificate[] certs =

 *     http://www.apache.org/licenses/LICENSE-2.0
    } catch (CertificateException expected) {
  @Test
      throws CertificateException, IOException, CertStoreException {
    CertificateValidationContext certContext =

    TestSslSocket sslSocket = mock(TestSslSocket.class, CALLS_REAL_METHODS);
  }
    TestSslEngine sslEngine = buildTrustManagerAndGetSslEngine();
    CertificateValidationContext certContext =
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    private SSLParameters sslParameters;

    X509Certificate[] certs =
          + " domain 'example.com' from peer leaf certificate");
            .setSafeRegex(
    return sslEngine;
      trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
    X509Certificate[] certs =

    verify(sslEngine, times(1)).getHandshakeSession();
        CertificateValidationContext.newBuilder()
    @Override
      throws CertificateException, IOException, CertStoreException {
        {new TestParam("*.test.youtube.com", SERVER_1_PEM_FILE, false, true)},
  @Test
import org.junit.runner.RunWith;
    }
    }
      fail("no exception thrown");
  @SuppressWarnings("deprecation")
        StringMatcher.newBuilder().setExact("Waterzooi.Test.google.be").setIgnoreCase(true).build();
    return sslParams;
  @Test
    final boolean expected;
        StringMatcher.newBuilder().setExact("sub.abc.test.youtube.com").build();
          throws CertificateException, IOException {
    StringMatcher stringMatcher = StringMatcher.newBuilder().setExact("x.foo.com").build();
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);

        CertificateUtils.toX509Certificates(TlsTesting.loadCert(BAD_SERVER_PEM_FILE));
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
      trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
    } catch (CertificateException expected) {
/*
      trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
import org.mockito.junit.MockitoRule;
  }
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
            .setIgnoreCase(testParam.ignoreCase)
    CertificateValidationContext certContext =
    TestSslSocket sslSocket = buildTrustManagerAndGetSslSocket();
        {new TestParam("*waterzooi", SERVER_1_PEM_FILE, false, false)},
    CertificateValidationContext certContext =
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
  public void oneIpAddressInPeerCertsMismatch() throws CertificateException, IOException {
  @SuppressWarnings("deprecation")
import static org.mockito.Mockito.CALLS_REAL_METHODS;
            .build();
        StringMatcher.newBuilder().setPrefix("waterZooi.").setIgnoreCase(false).build();
    X509Certificate[] certs =
  public void oneSanInPeerCerts_prefixIgnoreCase() throws CertificateException, IOException {
 *
    StringMatcher stringMatcher1 =

        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
  @Test
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    verify(sslEngine, times(1)).getHandshakeSession();
  public void oneSanInPeerCerts_safeRegex_ipAddress() throws CertificateException, IOException {
        StringMatcher.newBuilder()
      this.expected = expected;
            .setPrefix("waterzooi.") // test.google.be
import java.util.ArrayList;
    CertificateValidationContext certContext =
      throws CertificateException, IOException, CertStoreException {
  public void nullCertContextTest() throws CertificateException, IOException {
      assertThat(expected).hasMessageThat()
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    @SuppressWarnings("deprecation")

    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
    List<X509Certificate> caCerts = Arrays.asList(CertificateUtils
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
      throws CertificateException, IOException, CertStoreException {
  }
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
    StringMatcher stringMatcher =
            .addMatchSubjectAltNames(stringMatcher)
    X509Certificate[] certs =
    StringMatcher stringMatcher =
import javax.net.ssl.SSLParameters;
    trustManager = XdsTrustManagerFactory.createX509TrustManager(
  @Test
    CertificateValidationContext certContext =

        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
  @Test
            .addMatchSubjectAltNames(stringMatcher1)
      trustManager.verifySubjectAltNameInChain(null, certContext.getMatchSubjectAltNamesList());

      assertThat(testParam.expected).isTrue();
      throws CertificateException, IOException, CertStoreException {
  public void oneSanInPeerCertsVerifies_differentCase_expectException()
            .setSafeRegex(
  @SuppressWarnings("deprecation")
  @Test
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
      throws CertificateException, IOException, CertStoreException {
      this.sslParameters = sslParameters;
        ImmutableMap.of("example.com", caCerts), null, false);
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
    X509Certificate[] certs =

        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
      assertThat(testParam.expected).isFalse();
    } catch (CertificateException expected) {
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
          throws CertificateException, IOException {
    X509Certificate[] certs =
        .toX509Certificates(TlsTesting.loadCert(CA_PEM_FILE)));
    StringMatcher stringMatcher = StringMatcher.newBuilder().setExact("x.foo.com").build();
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
      fail("no exception thrown");
  public void oneSanInPeerCerts_prefix() throws CertificateException, IOException {
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
  }

    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
  }
  }
    public void setSSLParameters(SSLParameters sslParameters) {
  }
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(CLIENT_PEM_FILE));
            .build();
  }
  private SSLSession mockSession;

  }
import java.util.Collections;
      assertThat(expected).hasMessageThat().isEqualTo("Peer certificate(s) missing");
  @Test
import java.security.cert.CertificateException;
  @Rule
  @SuppressWarnings("deprecation")
            .build();
import javax.net.ssl.SSLSocket;
 */
    }
    X509Certificate[] certs =
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.BAD_WILDCARD_DNS_PEM_FILE;

package io.grpc.xds.internal.security.trust;
    StringMatcher stringMatcher =
    StringMatcher stringMatcher =
      trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
import static org.mockito.Mockito.mock;
    X509Certificate[] clientCerts =
    CertificateValidationContext certContext =
        ImmutableMap.of("example.com", caCerts), null, false);
            .addMatchSubjectAltNames(stringMatcher1) // should match suffix test.youTube.Com
        CertificateValidationContext.newBuilder()
            .build();
  private final TestParam testParam;
  public static Collection<Object[]> getParameters() {


        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    TestSslEngine sslEngine = buildTrustManagerAndGetSslEngine();
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
            .build();
import static org.mockito.Mockito.when;
      assertThat(expected).hasMessageThat().isEqualTo("Peer certificate SAN check failed");
  @Parameters(name = "{index}: {0}")
    CertificateValidationContext certContext =
import org.mockito.Mock;
  public void noSansInPeerCerts() throws CertificateException, IOException {
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CA_PEM_FILE;
    StringMatcher stringMatcher = StringMatcher.newBuilder().setExact("foo.com").build();
    StringMatcher stringMatcher =
 * You may obtain a copy of the License at
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
  }
        StringMatcher.newBuilder().setSuffix(".GooGle.BE").setIgnoreCase(true).build();
    StringMatcher stringMatcher = StringMatcher.newBuilder().setExact("x.foo.com").build();
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
  @Test
      trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
        StringMatcher.newBuilder()
    try {
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.SERVER_1_SPIFFE_PEM_FILE;

  }
    } catch (CertificateException expected) {
  @SuppressWarnings("deprecation")
  }
      trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
    TestSslEngine sslEngine = buildTrustManagerAndGetSslEngine();
import javax.net.ssl.SSLEngine;
        {new TestParam("192.168.1.3", SERVER_1_PEM_FILE, false, true)},
  @SuppressWarnings("deprecation")
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    X509Certificate[] badServerCert =
      assertThat(expected).hasMessageThat().isEqualTo("Peer certificate(s) missing");
  @Test
      assertThat(expected).hasMessageThat().isEqualTo("Peer certificate SAN check failed");
  public void checkClientTrustedSpiffeTrustMap()
          .endsWith("unable to find valid certification path to requested target");
    }
    X509Certificate[] certs =


import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_PEM_FILE;
    }
    X509Certificate[] serverCerts =
                RegexMatcher.newBuilder().setRegex("no-match-string|\\*\\.test\\.youtube\\.com"))
    assertThat(sslEngine.getSSLParameters().getEndpointIdentificationAlgorithm()).isEmpty();
      trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
  @Test
    SSLParameters sslParams = buildTrustManagerAndGetSslParameters();
        {new TestParam("w*a.test.google.be", SERVER_1_PEM_FILE, false, false)},
    SSLParameters sslParams = buildTrustManagerAndGetSslParameters();
    X509Certificate[] certs =
    CertificateValidationContext certContext =
            .setIgnoreCase(false)
    SSLParameters sslParams = new SSLParameters();
 *
      throws CertificateException, IOException, CertStoreException {

    X509Certificate[] certs =
  private abstract static class TestSslEngine extends SSLEngine {
    trustManager.checkServerTrusted(serverCerts, "ECDHE_ECDSA", sslSocket);
        {new TestParam("w*i.test.google.be", SERVER_1_PEM_FILE, false, true)},
      fail("no exception thrown");
  private X509ExtendedTrustManager mockDelegate;

            .build();
  }

    X509Certificate[] certs =
  @SuppressWarnings("deprecation")
  public void oneSanInPeerCertsPrefix_differentCase_expectException()
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
    X509Certificate[] certs =
  @Test
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());

  @Test

  private abstract static class TestSslSocket extends SSLSocket {
      assertThat(expected).hasMessageThat().isEqualTo("Peer certificate SAN check failed");
    }


  @SuppressWarnings("deprecation")

    X509Certificate[] certs = new X509Certificate[] {mockCert};
      throws CertificateException, IOException {
    }
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
    @SuppressWarnings("deprecation")
  }
    return sslSocket;
    return Arrays.asList(new Object[][] {

  public void oneSanInPeerCerts_suffix() throws CertificateException, IOException {
        StringMatcher.newBuilder().setExact("waterzooi.test.google.be").build();
            .build();
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
  @SuppressWarnings("deprecation")
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
        CertificateValidationContext.newBuilder()
  }
    StringMatcher stringMatcher =

  @Test
            .setIgnoreCase(false)
    private SSLParameters sslParameters;

    X509Certificate[] certs =
        {new TestParam("*.lyft.com", BAD_WILDCARD_DNS_PEM_FILE, false, false)},
  @SuppressWarnings("deprecation")
  private TestSslEngine buildTrustManagerAndGetSslEngine()
    } catch (CertificateException expected) {
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_SPIFFE_PEM_FILE));
    CertificateValidationContext certContext = CertificateValidationContext.getDefaultInstance();
  @Test
    try {
  @Mock

  @SuppressWarnings("deprecation")
  public void oneSanInPeerCerts_safeRegex1() throws CertificateException, IOException {
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_SPIFFE_PEM_FILE));
        ImmutableMap.of("unknown.com", caCerts), null, false);

  @Test
    X509Certificate[] certs =

      assertThat(expected).hasMessageThat().isEqualTo("Peer certificate SAN check failed");
    CertificateValidationContext certContext =
          new X509Certificate[0], certContext.getMatchSubjectAltNamesList());
      this.certFile = certFile;
      throws CertificateException, IOException, CertStoreException {
  public void missingPeerCerts() {
    TestSslEngine sslEngine = mock(TestSslEngine.class, CALLS_REAL_METHODS);
        StringMatcher.newBuilder().setContains("zooi.test.google").setIgnoreCase(false).build();
        {new TestParam("ly**ft.com", BAD_WILDCARD_DNS_PEM_FILE, false, false)},
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
    }
    TestSslEngine sslEngine = buildTrustManagerAndGetSslEngine();
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
    try {
          .endsWith("unable to find valid certification path to requested target");
    }
  @Test
  @SuppressWarnings("deprecation")

  @Test

    TestSslSocket sslSocket = buildTrustManagerAndGetSslSocket();
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
    } catch (CertificateException expected) {
    StringMatcher stringMatcher =
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();

  }
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(CA_PEM_FILE));
        CertificateValidationContext.newBuilder()
  }
import static io.grpc.xds.internal.security.CommonTlsContextTestsUtil.CLIENT_SPIFFE_PEM_FILE;
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
      assertThat(expected).hasMessageThat().isEqualTo("Peer certificate SAN check failed");
  @SuppressWarnings("deprecation")
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
      assertThat(expected).hasMessageThat().isEqualTo("Peer certificate SAN check failed");
    X509Certificate[] serverCerts =
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
import java.util.List;
    List<X509Certificate> caCerts = Arrays.asList(CertificateUtils
    public SSLParameters getSSLParameters() {
        CertificateValidationContext.newBuilder().addMatchSubjectAltNames(stringMatcher).build();
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
      fail("exception expected");
      trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
  private SSLParameters buildTrustManagerAndGetSslParameters()
    StringMatcher stringMatcher = StringMatcher.newBuilder().setExact("x.foo.com").build();
    CertificateValidationContext certContext =
  public void oneSanInPeerCerts_safeRegex_noMatch() throws CertificateException, IOException {
 * See the License for the specific language governing permissions and
  public void oneSanInPeerCerts_substringIgnoreCase() throws CertificateException, IOException {
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
    try {
import com.google.common.collect.ImmutableMap;
    CertificateValidationContext certContext =
    StringMatcher stringMatcher =
  public void testDnsWildcardPatterns()
  public XdsX509TrustManagerTest(TestParam testParam) {
import org.junit.runners.Parameterized.Parameters;
      fail("no exception thrown");
        .thenReturn(Collections.<List<?>>singleton(ImmutableList.of(Integer.valueOf(1), "foo")));
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(CLIENT_SPIFFE_PEM_FILE));
  @Test

      throws CertificateException, IOException {
    StringMatcher stringMatcher =
  public void checkServerTrustedSpiffeSslEngineTrustMap_missing_trust_domain()
  @SuppressWarnings("deprecation")
        CertificateValidationContext.newBuilder()

  @SuppressWarnings("deprecation")
    CertificateValidationContext certContext =
  @SuppressWarnings("deprecation")
      fail("exception expected");
    doReturn(mockSession).when(sslSocket).getHandshakeSession();
  }
            .build();
    } catch (CertificateException expected) {
    CertificateValidationContext certContext =
    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
        CertificateUtils.toX509Certificates(TlsTesting.loadCert(SERVER_1_PEM_FILE));
    X509Certificate[] serverCerts =
  @Test
    trustManager.checkServerTrusted(serverCerts, "ECDHE_ECDSA", sslEngine);
    StringMatcher stringMatcher =
        {new TestParam("xn--*.lyft.com", BAD_WILDCARD_DNS_PEM_FILE, false, false)},
    assertThat(sslEngine.getSSLParameters().getEndpointIdentificationAlgorithm()).isEmpty();
 * you may not use this file except in compliance with the License.
  @SuppressWarnings("deprecation")
  public void emptySanListContextTest() throws CertificateException, IOException {
    trustManager.verifySubjectAltNameInChain(certs, certContext.getMatchSubjectAltNamesList());
    }
  }
public class XdsX509TrustManagerTest {
 * Licensed under the Apache License, Version 2.0 (the "License");
    StringMatcher stringMatcher =

    trustManager = new XdsX509TrustManager(certContext, mockDelegate, false);
  @SuppressWarnings("deprecation")
 * Copyright 2019 The gRPC Authors
