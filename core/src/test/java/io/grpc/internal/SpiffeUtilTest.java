      assertEquals("certChain can't be empty", iae.getMessage());
    }
          {"spiffe://example.com", "example.com", ""},
              "/us"},
      SpiffeBundle tb = SpiffeUtil.loadTrustBundleFromFile(copyFileToTmp(SPIFFE_TRUST_BUNDLE));
      // Check the exception if JSON root element is different from 'trust_domains'
      IllegalArgumentException iae = assertThrows(IllegalArgumentException.class, () ->
      assertEquals("'kid' parameter must not be set." + DOMAIN_ERROR_MESSAGE, iae.getMessage());
import org.junit.runner.RunWith;
    public void extractSpiffeIdFailureTest() throws Exception {
      assertTrue(
          iae.getMessage());
      assertThrows(IllegalArgumentException.class, () -> SpiffeUtil.parse(uri));
      assertEquals(2, tb_ec.getBundleMap().get("test.example.com").size());
          "spiffe://exampleя.com/workload-1",
import static org.junit.Assert.assertEquals;
      // Check the exception if 'x5c' value cannot be parsed
import java.util.Collection;
    @Test
      for (int i = 0; i < 50; i++) {
      iae = assertThrows(IllegalArgumentException.class, () ->
import java.io.OutputStream;
          "spiff",
      // Check the exception if multiple certs are provided for 'x5c'
      assertEquals("Duplicate key found: google.com", iae.getMessage());
          "spiffe://user@trustdomain/path",
  }
    }
 * you may not use this file except in compliance with the License.
      Optional<SpiffeId> spiffeId = SpiffeUtil.extractSpiffeId(tb.getBundleMap().get("example.com")
          "://",
      assertEquals("foo.bar.com", spiffeId.get().getTrustDomain());
    @Parameters(name = "spiffeId={0}")
        "spiffebundle_corrupted_cert.json";
      iae = assertThrows(IllegalArgumentException.class, () -> SpiffeUtil
    public static Collection<String> data() {
      assertEquals("Path must not include a trailing '/'", iae.getMessage());

 * Unless required by applicable law or agreed to in writing, software
      iae = assertThrows(IllegalArgumentException.class, () -> SpiffeUtil
          copyFileToTmp(SPIFFE_TRUST_BUNDLE_WITH_EC_KTY));
import static org.junit.Assert.assertThrows;
      assertEquals(1, tb.getBundleMap().get("example.com").size());
      iae = assertThrows(IllegalArgumentException.class, () ->
 */
          .loadTrustBundleFromFile(copyFileToTmp(SPIFFE_TRUST_BUNDLE_WRONG_KID)));
          .loadTrustBundleFromFile("i_do_not_exist"));
      iae = assertThrows(IllegalArgumentException.class, () -> SpiffeUtil
      NullPointerException npe = assertThrows(NullPointerException.class, () -> SpiffeUtil
      assertEquals(
    public void spiffePathFormatTest() {

import org.junit.runners.Parameterized;
 * distributed under the License is distributed on an "AS IS" BASIS,
      assertEquals(3, tb_ec.getBundleMap().size());
    private static final String SPIFFE_TRUST_BUNDLE = "spiffebundle.json";


    }
    @Test
      // Check the exception if 'kid' has a value

          {"spiffe://trust-domain-name/path", "trust-domain-name", "/path"},
      assertEquals(
          SpiffeUtil.parse(null));
    @Test
          SpiffeUtil.parse("https://example.com"));
    private String copyFileToTmp(String fileName) throws Exception {
                                         .toArray(new X509Certificate[0]));

    public void parseSuccessTest() {
      // Check the exception if 'use' value differs from 'x509-svid'
      assertTrue(spiffeId.isPresent());

      assertTrue(spiffeId.isPresent());

    private static final String SPIFFE_TRUST_BUNDLE_WRONG_ROOT = "spiffebundle_wrong_root.json";
          "Did not contain expected substring: " + nsfe.getMessage(),
      assertEquals(12035488L, (long) tb.getSequenceNumbers().get("example.com"));
          {"spiffe://example.com/9eebccd2-12bf-40a6-b262-65fe0487d453", "example.com",
    }
    public void extractSpiffeIdSuccessTest() throws Exception {
import static org.junit.Assert.assertTrue;
      iae = assertThrows(IllegalArgumentException.class, () ->
      iae = assertThrows(IllegalArgumentException.class, () -> SpiffeUtil
              "/ns/staging/sa/default"},
    @Test


      assertEquals(12035488L, (long) tb_ec.getSequenceNumbers().get("example.com"));
  }
    }
    public void extractSpiffeIdParameterValidityTest() {
    }
  public static class CertificateApiTest {
          {"spiffe://trustdomain/abcdefghijklmnopqrstuvwxyz", "trustdomain",
          "spiffe:///path",
    public String trustDomain;
        longSpiffe.append("qwert");
    public void setUp() throws Exception {
    }
  public static class ParseFailureTest {
    private X509Certificate[] serverCert0;
          .extractSpiffeId(new X509Certificate[]{}));
    @Test
          {"spiffe://trustdomain/.a..", "trustdomain", "/.a.."},
    }
        " Certificate loading for trust domain 'google.com' failed.";
          + DOMAIN_ERROR_MESSAGE, iae.getMessage());

          "spiffe://example!com",
      assertFalse(SpiffeUtil.extractSpiffeId(leafWithoutSpiffeChain).isPresent());
          .loadCert(MULTI_URI_SAN_PEM_FILE));
          "piffe://trustdomain/path",
      assertEquals("Trust Domain maximum length is 255 characters", iae.getMessage());
      assertEquals("certChain", npe.getMessage());
            .getResourceAsStream(TEST_DIRECTORY_PREFIX + fileName);
import static org.junit.Assert.assertFalse;
      NullPointerException npe = assertThrows(NullPointerException.class, () -> SpiffeUtil

 *
          "",
      assertEquals("Spiffe Id must not contain query fragments", iae.getMessage());
  public static class ExceptionMessageTest {
      assertEquals("foo.bar.com", spiffeId.get().getTrustDomain());
    private static final String SERVER_0_PEM_FILE = "server0.pem";
  }
      assertEquals("Mandatory trust_domains element is missing", npe.getMessage());
 * You may obtain a copy of the License at
          {"spiffe://trustdomain0123456789/path", "trustdomain0123456789", "/path"},
import java.security.cert.X509Certificate;
      for (int i = 0; i < 405; i++) {
import org.junit.Before;
/*
          SpiffeUtil.parse("spiffe://"));
          iae.getMessage());

      assertEquals("Spiffe Id maximum length is 2048 characters", iae.getMessage());
          iae.getMessage());
    public void spiffeUriFormatTest() {
import org.junit.experimental.runners.Enclosed;
      assertEquals("Individual path segments must contain only letters, numbers, dots, dashes, and "
              "/abcdefghijklmnopqrstuvwxyz"},
          "Trust Domain must contain only letters, numbers, dots, dashes, and underscores "

          "spiffe",
    @Test
          SpiffeUtil.parse("spiffe://eXample.com"));
      // Check the exception if JSON root element is different from 'trust_domains'
import java.io.InputStream;
    private static final String SPIFFE_TRUST_BUNDLE_WRONG_USE = "spiffebundle_wrong_use.json";

          SpiffeUtil.parse("spiffe://example.com/us/."));
      NullPointerException npe = assertThrows(NullPointerException.class, () ->
      X509Certificate[] leafWithSpiffeChain = new X509Certificate[]{spiffeCert[0], serverCert0[0]};

      @SuppressWarnings("OrphanedFormatString")
          "://trustdomain",
          .loadTrustBundleFromFile(copyFileToTmp(SPIFFE_TRUST_BUNDLE_MALFORMED)));
    public String uri;
          iae.getMessage());

      assertEquals("Path must not include a trailing '/'", iae.getMessage());
          SpiffeUtil.extractSpiffeId(tb_ec.getBundleMap().get("example.com")
    private static final String SPIFFE_TRUST_BUNDLE_WRONG_SEQ = "spiffebundle_wrong_seq_type.json";
    public void loadTrustBundleFromFileFailureTest() {
          "spiffe:////",
      assertEquals("Individual path segments must not be relative path modifiers (i.e. ., ..)",

      iae = assertThrows(IllegalArgumentException.class, () ->
    private static final String MULTI_URI_SAN_PEM_FILE = "spiffe_multi_uri_san_cert.pem";
    }
      // Check that the SPIFFE ID is extracted only from the leaf cert in the chain (spiffeCert
      Optional<SpiffeId> spiffeId = SpiffeUtil.extractSpiffeId(spiffeCert);
      IllegalArgumentException iae = assertThrows(IllegalArgumentException.class, () ->

    @Test
          .extractSpiffeId(null));
          .loadTrustBundleFromFile(copyFileToTmp(SPIFFE_TRUST_BUNDLE_WRONG_ROOT)));
      iae = assertThrows(IllegalArgumentException.class, () ->

      assertEquals(-1L, (long) tb.getSequenceNumbers().get("test.example.com"));
      assertEquals(3, tb.getBundleMap().size());
      X509Certificate[] leafWithoutSpiffeChain =
      iae = assertThrows(IllegalArgumentException.class, () ->
    public String uri;
    @Test
        fileStream.flush();
import io.grpc.testing.TlsTesting;
    private static final String TEST_DIRECTORY_PREFIX = "io/grpc/internal/";
      iae = assertThrows(IllegalArgumentException.class, () -> SpiffeUtil
      iae = assertThrows(IllegalArgumentException.class, () ->

      assertEquals("Individual path segments must not be empty", iae.getMessage());
          .loadTrustBundleFromFile(copyFileToTmp(SPIFFE_TRUST_BUNDLE_CORRUPTED_CERT)));

      Optional<SpiffeUtil.SpiffeId> spiffeId = SpiffeUtil.extractSpiffeId(serverCert0);
      }
  }
    public String path;
import org.junit.rules.TemporaryFolder;
    private static final String SPIFFE_TRUST_BUNDLE_WRONG_MULTI_CERTS =

    public void parseFailureTest() {
 *
              .toArray(new X509Certificate[0]));
      assertTrue(spiffeId_ec.isPresent());
          SpiffeUtil.parse(longSpiffe.toString()));
      // Check the exception if JSON file doesn't contain an object
          {"spiffe://staging.example.com/payments/mysql", "staging.example.com", "/payments/mysql"},

      assertTrue(iae.getMessage().contains("SPIFFE Trust Bundle should be a JSON object."));
    private static final String SPIFFE_TRUST_BUNDLE_WITH_EC_KTY = "spiffebundle_ec.json";
          SpiffeUtil.parse(longTrustDomain.toString()));
    @Parameter
      }

    private X509Certificate[] spiffeCert;
    private static final String SPIFFE_TRUST_BUNDLE_WRONG_KID = "spiffebundle_wrong_kid.json";
import io.grpc.internal.SpiffeUtil.SpiffeBundle;

    private static final String SPIFFE_TRUST_BUNDLE_MALFORMED = "spiffebundle_malformed.json";
          {"spiffe://trustdomain/0123456789", "trustdomain", "/0123456789"},
      assertEquals(2, tb.getSequenceNumbers().size());
    public void loadTrustBundleFromFileSuccessTest() throws Exception {
      StringBuilder longTrustDomain = new StringBuilder("spiffe://pi.eu.");
              "/9eebccd2-12bf-40a6-b262-65fe0487d453"},
      assertEquals(path, spiffeId.getPath());
 * limitations under the License.
          .loadTrustBundleFromFile(copyFileToTmp(SPIFFE_TRUST_BUNDLE_WRONG_KTY)));
    private static final String SPIFFE_TRUST_BUNDLE_WRONG_KTY = "spiffebundle_wrong_kty.json";
import org.junit.Rule;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
      ClassCastException cce = assertThrows(ClassCastException.class, () -> SpiffeUtil
      assertEquals(-1L, (long) tb_ec.getSequenceNumbers().get("test.example.com"));
    private static final String SPIFFE_TRUST_BUNDLE_DUPLICATES = "spiffebundle_duplicates.json";
          SpiffeUtil.parse("spiffe://example.com/us!"));

    }
          {"spiffe://example.com/us", "example.com", "/us"},
      SpiffeUtil.SpiffeId spiffeId = SpiffeUtil.parse(uri);

          .loadTrustBundleFromFile(copyFileToTmp(SPIFFE_TRUST_BUNDLE_WRONG_USE)));
    }
          "spiffe://trust%20domain/path",
          SpiffeUtil.parse("spiffe://example.com/workload#1"));
  public static class ParseSuccessTest {
      IllegalArgumentException iae = assertThrows(IllegalArgumentException.class, () -> SpiffeUtil
          "spiffe:// /",

      }
    public void spiffeTrustDomainFormatTest() {
      assertEquals("foo.bar.com", spiffeId_ec.get().getTrustDomain());
      assertEquals("uri", npe.getMessage());
        longTrustDomain.append("pi.eu");
        ByteStreams.copy(resourceStream, fileStream);

    @Parameter(1)
          "http://trustdomain/path",
      assertEquals("Multiple URI SAN values found in the leaf cert.", iae.getMessage());

    private static final String SPIFFE_TRUST_BUNDLE_CORRUPTED_CERT =
    @Parameter(2)
          .loadTrustBundleFromFile(copyFileToTmp(SPIFFE_TRUST_BUNDLE_WRONG_SEQ)));
 * See the License for the specific language governing permissions and
          {"spiffe://trustdomain/abc0123.-_", "trustdomain", "/abc0123.-_"},
      NullPointerException npe = assertThrows(NullPointerException.class, () -> SpiffeUtil
      IllegalArgumentException iae = assertThrows(IllegalArgumentException.class, () -> SpiffeUtil
      assertTrue(SpiffeUtil.extractSpiffeId(leafWithSpiffeChain).isPresent());
          OutputStream fileStream = new FileOutputStream(tempFile)) {
      return Arrays.asList(new String[][] {
import org.junit.runners.Parameterized.Parameters;
      return tempFile.toString();


    @Test
      File tempFile = tempFolder.newFile(fileName);
      return Arrays.asList(
import org.junit.Test;
      Optional<SpiffeId> spiffeId_ec =
          "://trustdomain/path",
package io.grpc.internal;
          "spiffe:/trustdomain/path",
      assertEquals("Exactly 1 certificate is expected, but 2 found." + DOMAIN_ERROR_MESSAGE,
      assertEquals("Trust Domain can't be empty", iae.getMessage());
    }
      // contains it, but serverCert0 does not).
        "spiffebundle_wrong_multi_certs.json";
    @Test
          SpiffeUtil.parse("spiffe://example.com//"));

      StringBuilder longSpiffe = new StringBuilder("spiffe://mydomain%21com/");
          .loadTrustBundleFromFile(copyFileToTmp(SPIFFE_TRUST_BUNDLE_DUPLICATES)));
    public void extractSpiffeIdFromChainTest() throws Exception {
          + "underscores ([a-zA-Z0-9.-_])", iae.getMessage());

  @RunWith(Parameterized.class)
      IllegalArgumentException iae = assertThrows(IllegalArgumentException.class, () ->

import java.io.File;
import com.google.common.io.ByteStreams;
          {"spiffe://staging.example.com/payments/web-fe", "staging.example.com",
@RunWith(Enclosed.class)
      // Check the exception if JSON contains duplicates
    @Before
          {"spiffe://k8s-west.example.com/ns/staging/sa/default", "k8s-west.example.com",
          );
import java.io.FileNotFoundException;
import org.junit.runners.Parameterized.Parameter;

          "spiffe:///",


          "spiffe://example.com/us/florida/miamiя",
          {"spIFfe://qa-staging.final_check.example.com/us", "qa-staging.final_check.example.com",
          new X509Certificate[]{serverCert0[0], spiffeCert[0]};
    private static final String SPIFFE_PEM_FILE = "spiffe_cert.pem";
          .extractSpiffeId(multipleUriSanCert));
import io.grpc.internal.SpiffeUtil.SpiffeId;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Copyright 2024 The gRPC Authors
          SpiffeUtil.parse("spiffe://example.com/workload-1?t=1"));
      assertEquals(0, tb_ec.getBundleMap().get("test.google.com.au").size());
import com.google.common.base.Optional;
      iae = assertThrows(IllegalArgumentException.class, () ->
    }
          {"spiffe://example.com/country/us/state/FL/city/Miami", "example.com",
      iae = assertThrows(IllegalArgumentException.class, () -> SpiffeUtil
    private X509Certificate[] multipleUriSanCert;
      try (InputStream resourceStream = SpiffeUtilTest.class.getClassLoader()
          .loadTrustBundleFromFile(null));

      assertEquals("/client/workload/1", spiffeId.get().getPath());
    }
    }
              "/Czech.Republic/region0.1/city_of-Prague"},
          "spiffe://trust.domain/../path"
          nsfe.getMessage().contains("i_do_not_exist"));

  @RunWith(Parameterized.class)
          "'kty' parameter must be one of [RSA, EC] but 'null' found." + DOMAIN_ERROR_MESSAGE,
      spiffeCert = CertificateUtils.getX509Certificates(TlsTesting.loadCert(SPIFFE_PEM_FILE));
      assertEquals("'use' parameter must be 'x509-svid' but 'i_am_not_x509-svid' found."
    @Rule public TemporaryFolder tempFolder = new TemporaryFolder();
          {"SPIFFE://example.com/Czech.Republic/region0.1/city_of-Prague", "example.com",
    @Parameter
    @Test
      assertEquals(1, tb_ec.getBundleMap().get("example.com").size());
          SpiffeUtil.parse("spiffe://example.com/us//miami"));
}
      assertTrue(cce.getMessage().contains("Number expected to be long"));
    @Test
      assertEquals("Certificate can't be parsed." + DOMAIN_ERROR_MESSAGE, iae.getMessage());
      SpiffeBundle tb_ec = SpiffeUtil.loadTrustBundleFromFile(
      iae = assertThrows(IllegalArgumentException.class, () ->
    public void loadTrustBundleFromFileParameterValidityTest() {
      FileNotFoundException nsfe = assertThrows(FileNotFoundException.class, () -> SpiffeUtil
      });
              "/country/us/state/FL/city/Miami"},
      multipleUriSanCert = CertificateUtils.getX509Certificates(TlsTesting
      assertEquals(trustDomain, spiffeId.getTrustDomain());
          {"spiffe://trustdomain/...", "trustdomain", "/..."},
    private static final String DOMAIN_ERROR_MESSAGE =
 *
      assertEquals(0, tb.getBundleMap().get("test.google.com.au").size());
          "//trustdomain/path",
              "/payments/web-fe"},
          SpiffeUtil.parse("spiffe://example.com/"));
      assertEquals(2, tb.getBundleMap().get("test.example.com").size());
    public static Collection<String[]> data() {
public class SpiffeUtilTest {
      assertEquals("trustBundleFile", npe.getMessage());
      assertFalse(spiffeId.isPresent());
      assertEquals(2, tb_ec.getSequenceNumbers().size());
      assertEquals("Spiffe Id must not contain query parameters", iae.getMessage());
              + "([a-z0-9.-_])",
      assertEquals("Spiffe Id must start with spiffe://", iae.getMessage());
          .loadTrustBundleFromFile(copyFileToTmp(SPIFFE_TRUST_BUNDLE_WRONG_MULTI_CERTS)));
      // Check the exception if 'kty' value differs from 'RSA'
    @Parameters(name = "spiffeId={0}")
import java.util.Arrays;
      serverCert0 = CertificateUtils.getX509Certificates(TlsTesting.loadCert(SERVER_0_PEM_FILE));

import io.grpc.util.CertificateUtils;
    }
import java.io.FileOutputStream;
      IllegalArgumentException iae = assertThrows(IllegalArgumentException.class, () -> SpiffeUtil
