import java.security.cert.CertificateFactory;
          + "yXCC1hrpMB8GA1UdIwQYMBaAFJLkXGlTYKISiGd+K/Ijh4IOEpHBMAoGCCqGSM49"
  public void createForClient_withNullStub_throwsError() {
    trustManager.checkClientTrusted(getCerts(), /* authType= */ "");
            IllegalArgumentException.class,

  public void checkServerTrusted_getsIntendedFailureResponse() throws CertificateException {
  }
          + "WhgPMjA1MDA2MTMxOTQ5NTFaMB8xHTAbBgNVBAMMFGxlYWZjZXJ0LmV4YW1wbGUu"
 * See the License for the specific language governing permissions and


    assertThat(expected).hasMessageThat().contains("Intended failure.");
/*
 *
          + "HzEdMBsGA1UEAwwUcm9vdGNlcnQuZXhhbXBsZS5jb20wIBcNMjMwMTI2MTk0OTUx"
  @Test
        .setVerificationResult(FakeWriter.VerificationResult.FAILURE)

    assertThat(expected).hasMessageThat().isEqualTo("Failed to send request to S2A.");
package io.grpc.s2a.internal.handshaker;
    assertThat(expected).hasMessageThat().contains("Error occurred in response from S2A");
    assertThat(trustManager.getAcceptedIssuers()).isNull();
  }
    writer.setVerificationResult(FakeWriter.VerificationResult.SUCCESS);
            () -> trustManager.checkClientTrusted(getCerts(), /* authType= */ ""));
  @Test
    // Expect no exception.
  }
import java.security.cert.X509Certificate;
  public void setUp() {
        assertThrows(
public final class S2ATrustManagerTest {
        S2ATrustManager.createForClient(stub, FAKE_HOSTNAME, /* localIdentity= */ Optional.empty());
          CertificateFactory.getInstance("X.509")
  @Test
    S2ATrustManager trustManager =
    S2ATrustManager trustManager =
    S2ATrustManager trustManager =
  @Test
      throws CertificateException {
import io.grpc.s2a.internal.handshaker.S2AIdentity;

  private S2AStub stub;

    CertificateException expected =
  public void checkServerTrusted_getsIntendedFailureFromServer() throws CertificateException {
import static com.google.common.truth.Truth.assertThat;
}      throws CertificateException {
            () -> trustManager.checkServerTrusted(getCerts(), /* authType= */ ""));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    CertificateException expected =


import org.junit.runner.RunWith;
    CertificateException expected =
        .setFailureReason("Intended failure.");
        S2ATrustManager.createForClient(stub, FAKE_HOSTNAME, /* localIdentity= */ Optional.empty());
    writer.setBehavior(FakeWriter.Behavior.ERROR_RESPONSE);
    CertificateException expected =
  public void checkClientTrusted_getsIntendedFailureStatusInResponse() throws CertificateException {

        assertThrows(
            CertificateException.class,
    S2ATrustManager trustManager =

  }
            CertificateException.class,
    S2ATrustManager trustManager =
            IllegalArgumentException.class,
  }
          + "b2QuZ29vZ2xlLmNvbS9wMS9wMoIUZm9vLnByb2Quc3BpZmZlLmdvb2eCHG1hY2hp"
  public void checkServerTrusted_withLocalIdentity_getsSuccessResponse()
        S2ATrustManager.createForClient(stub, FAKE_HOSTNAME, /* localIdentity= */ Optional.empty());
  public void checkServerTrusted_getsIntendedFailureStatusInResponse() throws CertificateException {
    assertThat(expected).hasMessageThat().isNull();
      (X509Certificate)
  }
        assertThrows(

import org.junit.Test;
                    /* stub= */ null, FAKE_HOSTNAME, /* localIdentity= */ Optional.empty()));

    CertificateException expected =
            () -> trustManager.checkServerTrusted(getCerts(), /* authType= */ ""));
    S2ATrustManager trustManager =

              .generateCertificate(new ByteArrayInputStream(decoded))
 * Licensed under the Apache License, Version 2.0 (the "License");

  }
    // Expect no exception.
        assertThrows(
    trustManager.checkClientTrusted(getCerts(), /* authType= */ "");

                S2ATrustManager.createForClient(
  public void checkServerTrusted_withEmptyCertificateChain_throwsException()
  @Test
    NullPointerException expected =
    writer.setVerificationResult(FakeWriter.VerificationResult.SUCCESS);
  private static final String FAKE_HOSTNAME = "Fake-Hostname";

        S2ATrustManager.createForClient(stub, FAKE_HOSTNAME, /* localIdentity= */ Optional.empty());
  }
  @Test

        S2ATrustManager.createForClient(
 * distributed under the License is distributed on an "AS IS" BASIS,
    S2ATrustManager trustManager =
  private FakeWriter writer;

        assertThrows(
    IllegalArgumentException expected =
        S2ATrustManager.createForClient(stub, FAKE_HOSTNAME, /* localIdentity= */ Optional.empty());
            NullPointerException.class,
    assertThat(expected).hasMessageThat().isNull();
 *
  }
  @Test

            stub, FAKE_HOSTNAME, Optional.of(S2AIdentity.fromSpiffeId("fake-spiffe-id")));
          + "8wkyCZQzJSf0IfNn9NKtfzL2V/blteULO0o9Da8e2Avaj+XCKfFTc7salMo/waOB"
 *
            CertificateException.class,

        .setVerificationResult(FakeWriter.VerificationResult.FAILURE)
      throws CertificateException {
          + "BAMCA0kAMEYCIQCZDW472c1/4jEOHES/88X7NTqsYnLtIpTjp5PZ62z3sAIhAN1J"


  public void checkClientTrusted_withLocalIdentity_getsSuccessResponse()

    byte[] decoded = Base64.getDecoder().decode(CLIENT_CERT_PEM);

        S2ATrustManager.createForClient(stub, FAKE_HOSTNAME, /* localIdentity= */ Optional.empty());
import java.io.ByteArrayInputStream;
            () -> trustManager.checkClientTrusted(getCerts(), /* authType= */ ""));
        S2ATrustManager.createForClient(stub, FAKE_HOSTNAME, /* localIdentity= */ Optional.empty());
    trustManager.checkServerTrusted(getCerts(), /* authType= */ "");

  public void checkClientTrusted_getsSuccessResponse() throws CertificateException {
    writer
    writer
            () -> trustManager.checkClientTrusted(getCerts(), /* authType= */ ""));
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void getAcceptedIssuers_returnsExpectedNullResult() {
import java.util.Base64;
        S2ATrustManager.createForClient(stub, FAKE_HOSTNAME, /* localIdentity= */ Optional.empty());
    NullPointerException expected =
    writer.setVerificationResult(FakeWriter.VerificationResult.SUCCESS);
    // Expect no exception.
        assertThrows(

    writer.setReader(stub.getReader());
        .setFailureReason("Intended failure.");
  @Test
        S2ATrustManager.createForClient(stub, FAKE_HOSTNAME, /* localIdentity= */ Optional.empty());
          + "vxvbxt9ySdFO+cW7oLBEkCwUicBhxJi5VfQeQypT";
    assertThat(expected).hasMessageThat().isEqualTo("Failed to send request to S2A.");
  @Test
    trustManager.checkServerTrusted(getCerts(), /* authType= */ "");
                S2ATrustManager.createForClient(
            CertificateException.class,
            () -> trustManager.checkServerTrusted(getCerts(), /* authType= */ ""));
            CertificateException.class,

  }
import java.util.Optional;

  }
  @Test
  @Test

    assertThat(expected).hasMessageThat().contains("Certificate chain has zero certificates.");

    S2ATrustManager trustManager =

    writer.setBehavior(FakeWriter.Behavior.ERROR_STATUS);


 * Copyright 2024 The gRPC Authors

    writer.setVerificationResult(FakeWriter.VerificationResult.SUCCESS);
  @Test
    };
        S2ATrustManager.createForClient(stub, FAKE_HOSTNAME, /* localIdentity= */ Optional.empty());
    writer.setVerificationResult(FakeWriter.VerificationResult.SUCCESS);
          + "AQUFBwMBMAwGA1UdEwEB/wQCMAAwYQYDVR0RBFowWIYic3BpZmZlOi8vZm9vLnBy"
import java.security.cert.CertificateException;


  public void checkServerTrusted_getsSuccessResponse() throws CertificateException {
    writer.setBehavior(FakeWriter.Behavior.ERROR_RESPONSE);
  @Before
    S2ATrustManager trustManager =
      throws CertificateException {
    S2ATrustManager trustManager =
    assertThat(expected).hasMessageThat().contains("Error occurred in response from S2A");
  }

                    stub, /* hostname= */ null, /* localIdentity= */ Optional.empty()));

  private X509Certificate[] getCerts() throws CertificateException {
@RunWith(JUnit4.class)
          + "bmUtbmFtZS5wcm9kLmdvb2dsZS5jb20wHQYDVR0OBBYEFETY6Cu/aW924nfvUrOs"
    S2ATrustManager trustManager =
 * limitations under the License.
  }
            () ->
  @Test
        assertThrows(
 * You may obtain a copy of the License at
 */
            stub, FAKE_HOSTNAME, Optional.of(S2AIdentity.fromSpiffeId("fake-spiffe-id")));
            CertificateException.class,
        S2ATrustManager.createForClient(stub, FAKE_HOSTNAME, /* localIdentity= */ Optional.empty());

    writer.setVerificationResult(FakeWriter.VerificationResult.SUCCESS);
  private static final String CLIENT_CERT_PEM =
 * you may not use this file except in compliance with the License.
  }
  @Test

      "MIICKjCCAc+gAwIBAgIUC2GShcVO+5Zkml+7VO3OQ+B2c7EwCgYIKoZIzj0EAwIw"
    assertThat(expected).hasMessageThat().contains("Certificate chain has zero certificates.");
            NullPointerException.class,
import static org.junit.Assert.assertThrows;
    CertificateException expected =
import org.junit.runners.JUnit4;
        S2ATrustManager.createForClient(
          + "5jCB4zAOBgNVHQ8BAf8EBAMCB4AwIAYDVR0lAQH/BBYwFAYIKwYBBQUHAwIGCCsG"
          + "Y29tMFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEeciYZgFAZjxyzTrklCRIWpad"
        assertThrows(
  public void checkClientTrusted_getsIntendedFailureFromServer() throws CertificateException {
            () -> trustManager.checkServerTrusted(new X509Certificate[] {}, /* authType= */ ""));
            () ->
  }
    writer.setBehavior(FakeWriter.Behavior.ERROR_STATUS);
    IllegalArgumentException expected =
  }
  public void checkClientTrusted_withEmptyCertificateChain_throwsException()
    S2ATrustManager trustManager =
    // Expect no exception.
 * Unless required by applicable law or agreed to in writing, software
            () -> trustManager.checkClientTrusted(new X509Certificate[] {}, /* authType= */ ""));
        assertThrows(
  }
  public void checkClientTrusted_getsIntendedFailureResponse() throws CertificateException {
        assertThrows(

  public void createForClient_withNullHostname_throwsError() {


    return new X509Certificate[] {
    assertThat(expected).hasMessageThat().contains("Intended failure.");
    S2ATrustManager trustManager =
    stub = S2AStub.newInstanceForTesting(writer);

import org.junit.Before;
  @Test
    writer = new FakeWriter();
