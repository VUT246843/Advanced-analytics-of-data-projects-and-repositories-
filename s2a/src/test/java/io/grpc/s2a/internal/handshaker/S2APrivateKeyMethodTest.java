            S2APrivateKeyMethod.convertOpenSslSignAlgToS2ASignAlg(
    writer.setReader(stub.getReader());
    expect
    assertThat(verifySignature(DATA_TO_SIGN, signature, "SHA256withECDSA")).isTrue();
  }
    InputStream leafCert =
        .that(
    byte[] signature =


        keyMethod.sign(
            "Error occurred in response from S2A, error code: 255, error message: \"Only ECDSA key"
        assertThrows(
  }
    expect
import com.google.s2a.proto.v2.SessionResp;

  @Test
            DATA_TO_SIGN);
package io.grpc.s2a.internal.handshaker;
    S2AIdentity fakeIdentity = S2AIdentity.fromSpiffeId("fake-spiffe-id");
 * limitations under the License.
    Signature sig = Signature.getInstance(signatureAlgorithm);
            CertificateFactory.getInstance("X.509")
    return sig.verify(signature);
import io.grpc.s2a.internal.handshaker.S2AIdentity;
  public void createOnNullStub_returnsNullPointerException() {
  public void decrypt_unsupportedOperation() {
        .hasMessageThat()
    when(mockStub.send(req))
  @Test
                    OffloadPrivateKeyOperationResp.newBuilder()
            S2APrivateKeyMethod.convertOpenSslSignAlgToS2ASignAlg(
        .isEqualTo(SignatureAlgorithm.S2A_SSL_SIGN_RSA_PKCS1_SHA384);
  public void signWithSha256_success() throws Exception {
    assertThat(signature).isNotEmpty();
                + " available.\".");
    writer.initializePrivateKey().setBehavior(FakeWriter.Behavior.OK_STATUS);
                .setOffloadPrivateKeyOperationResp(
        .that(
                    .setOperation(OffloadPrivateKeyOperationReq.PrivateKeyOperation.SIGN)
    assertThat(verifySignature(DATA_TO_SIGN, signature, "SHA384withECDSA")).isTrue();
                OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PSS_RSAE_SHA384))
            () ->
  }
    S2AStub mockStub = mock(S2AStub.class);
                    .setSignatureAlgorithm(SignatureAlgorithm.S2A_SSL_SIGN_ECDSA_SECP256R1_SHA256)
    assertThat(e)
            S2AConnectionException.class,
            OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP256R1_SHA256,
  @Test
public final class S2APrivateKeyMethodTest {
    S2AConnectionException e =
    byte[] signature =
import java.io.InputStream;
    writer.initializePrivateKey().setBehavior(FakeWriter.Behavior.OK_STATUS);
  @Test
    byte[] signature =

        .contains(
        assertThrows(
    expect
  @Test
        keyMethod.sign(
        keyMethod.sign(
    writer.initializePrivateKey().setBehavior(FakeWriter.Behavior.OK_STATUS);
            UnsupportedOperationException.class,
            S2APrivateKeyMethod.convertOpenSslSignAlgToS2ASignAlg(
                    /* engine= */ null,
  }

import java.security.cert.CertificateFactory;
    return cert.getPublicKey();
    X509Certificate cert =
            /* engine= */ null,

import static org.mockito.Mockito.when;
    keyMethod = S2APrivateKeyMethod.create(stub, /* localIdentity= */ Optional.empty());
            "Error occurred in response from S2A, error code: 1, error message: \"Intended ERROR"

                OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PSS_RSAE_SHA512))
  }
    OpenSslPrivateKeyMethod keyMethodWithFakeIdentity =
import org.junit.runners.JUnit4;
            S2APrivateKeyMethod.convertOpenSslSignAlgToS2ASignAlg(
/*
        .that(
    expect
 *
            () -> keyMethod.decrypt(/* engine= */ null, DATA_TO_SIGN));
  }
            S2APrivateKeyMethod.convertOpenSslSignAlgToS2ASignAlg(
    assertThat(e).hasMessageThat().contains("decrypt is not supported.");
            .setLocalIdentity(fakeIdentity.getIdentity())
        .hasMessageThat()
        .isEqualTo(SignatureAlgorithm.S2A_SSL_SIGN_RSA_PSS_RSAE_SHA256);
        leafCert)));


        S2APrivateKeyMethod.create(mockStub, Optional.of(fakeIdentity));
        .that(
        .that(
    assertThat(signature).isEqualTo(expectedOutbytes);
import org.junit.runner.RunWith;
            .build();
  public void signWithSha512_success() throws Exception {

                    DATA_TO_SIGN));
                    DATA_TO_SIGN));
import static org.mockito.Mockito.mock;
import java.util.Optional;

        .that(
                OffloadPrivateKeyOperationReq.newBuilder()
    assertThat(e)
import java.security.PublicKey;

  private static final byte[] DATA_TO_SIGN = "random bytes for signing.".getBytes(UTF_8);
                OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PKCS1_SHA512))
        .contains(
        .isEqualTo(SignatureAlgorithm.S2A_SSL_SIGN_RSA_PSS_RSAE_SHA384);
import com.google.common.truth.Expect;
  private FakeWriter writer;
  private static PublicKey extractPublicKeyFromPem(String pem) throws Exception {
  }
import io.grpc.netty.GrpcSslContexts;
        .thenReturn(

  }
        .contains(
import static java.nio.charset.StandardCharsets.UTF_8;
  public void signatureAlgorithmConversion_success() {
import org.junit.Before;
        (X509Certificate)
                + " algorithms are supported.\".");
                OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP256R1_SHA256))
            OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP521R1_SHA512,
            S2APrivateKeyMethod.convertOpenSslSignAlgToS2ASignAlg(
            OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP256R1_SHA256,
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
    stub = S2AStub.newInstanceForTesting(writer);
  @Test
        assertThrows(
import com.google.protobuf.ByteString;
                OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP384R1_SHA384))
    assertThat(e)
    assertThat(e).hasMessageThat().contains("No valid response received from S2A.");

            /* engine= */ null,
            UnsupportedOperationException.class,
  @Before
import org.junit.Test;
            OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP384R1_SHA384,
    // This is line is to ensure that JNI correctly links the necessary objects. Without this, we
            S2AConnectionException.class,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    expect
    assertThat(e).hasMessageThat().contains("Signature Algorithm -1 is not supported.");
    writer.initializePrivateKey().setBehavior(FakeWriter.Behavior.ERROR_STATUS);
            S2APrivateKeyMethod.convertOpenSslSignAlgToS2ASignAlg(

    writer = new FakeWriter();
 *
    // get `java.lang.UnsatisfiedLinkError` on
        assertThrows(
                    DATA_TO_SIGN));
  }
import static org.mockito.Mockito.verify;
import com.google.s2a.proto.v2.OffloadPrivateKeyOperationResp;
                    .setRawBytes(ByteString.copyFrom(DATA_TO_SIGN)))

    UnsupportedOperationException e =
        SessionReq.newBuilder()
import org.junit.Rule;
  @Test
    assertThrows(
import com.google.s2a.proto.v2.SessionReq;
  @Test
 * You may obtain a copy of the License at
            SessionResp.newBuilder()
        () -> S2APrivateKeyMethod.create(/* stub= */ null, /* localIdentity= */ Optional.empty()));

    GrpcSslContexts.configure(SslContextBuilder.forClient());
                    /* engine= */ null,
    byte[] expectedOutbytes = "fake out bytes".getBytes(UTF_8);
    expect
    expect
        .that(


    assertThat(signature).isNotEmpty();
                keyMethod.sign(
            /* engine= */ null,
    sig.update(dataToSign);
import static org.junit.Assert.assertThrows;
    sig.initVerify(extractPublicKeyFromPem(FakeWriter.convertInputStreamToString(
            DATA_TO_SIGN);
            "Error occurred in response from S2A, error code: 255, error message: \"No Private Key"
  @Test

    UnsupportedOperationException e =
  @Test
            S2APrivateKeyMethod.convertOpenSslSignAlgToS2ASignAlg(
        NullPointerException.class,
            DATA_TO_SIGN);
 * you may not use this file except in compliance with the License.


  }
import java.security.Signature;
            /* engine= */ null,
import static com.google.common.truth.Truth.assertThat;
    assertThat(signature).isNotEmpty();

                    DATA_TO_SIGN));
            () -> S2APrivateKeyMethod.convertOpenSslSignAlgToS2ASignAlg(-1));
        .that(
                    /* engine= */ null,

@RunWith(JUnit4.class)
  }
        .hasMessageThat()
                OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PSS_RSAE_SHA256))
 *     http://www.apache.org/licenses/LICENSE-2.0
  private S2APrivateKeyMethod keyMethod;

 * Copyright 2024 The gRPC Authors
    writer.initializePrivateKey().setBehavior(FakeWriter.Behavior.OK_STATUS);
    S2AConnectionException e =

                keyMethod.sign(
  @Rule public final Expect expect = Expect.create();
    writer.initializePrivateKey().setBehavior(FakeWriter.Behavior.EMPTY_RESPONSE);

                keyMethod.sign(
            .setOffloadPrivateKeyOperationReq(
            () ->

import java.security.cert.X509Certificate;
import com.google.s2a.proto.v2.OffloadPrivateKeyOperationReq;
        .isEqualTo(SignatureAlgorithm.S2A_SSL_SIGN_RSA_PKCS1_SHA256);
                        .setOutBytes(ByteString.copyFrom(expectedOutbytes)))
                .build());
    writer.resetPrivateKey().setBehavior(FakeWriter.Behavior.OK_STATUS);
        assertThrows(
  public void fakelocalIdentity_signWithSha256_success() throws Exception {
  private static boolean verifySignature(
  }
                    OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP256R1_SHA256,
  public void signatureAlgorithmConversion_unsupportedOperation() {
    byte[] signature =
 * See the License for the specific language governing permissions and
        .isEqualTo(SignatureAlgorithm.S2A_SSL_SIGN_RSA_PSS_RSAE_SHA512);
    // `io.netty.internal.tcnative.NativeStaticallyReferencedJniMethods.sslSignRsaPkcsSha1()`
  public void sign_getsErrorResponse() throws Exception {
        keyMethodWithFakeIdentity.sign(
                    OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP256R1_SHA256,
 * Unless required by applicable law or agreed to in writing, software
        .isEqualTo(SignatureAlgorithm.S2A_SSL_SIGN_RSA_PKCS1_SHA512);

            DATA_TO_SIGN);
import java.io.ByteArrayInputStream;
            () ->
  @Test
  }

                OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PKCS1_SHA256))
    SessionReq req =
    leafCert.close();
    expect
                keyMethod.sign(
                OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP521R1_SHA512))
import io.netty.handler.ssl.SslContextBuilder;
 * distributed under the License is distributed on an "AS IS" BASIS,
  private S2AStub stub;
    S2AConnectionException e =
  }
                    OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PKCS1_SHA256,
        .isEqualTo(SignatureAlgorithm.S2A_SSL_SIGN_ECDSA_SECP521R1_SHA512);

        S2APrivateKeyMethodTest.class.getClassLoader().getResourceAsStream("leaf_cert_ec.pem");


                    OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP256R1_SHA256,
    verify(mockStub).send(req);
            () ->
    expect
        .isEqualTo(SignatureAlgorithm.S2A_SSL_SIGN_ECDSA_SECP256R1_SHA256);

  public void setUp() {
        .isEqualTo(SignatureAlgorithm.S2A_SSL_SIGN_ECDSA_SECP384R1_SHA384);
  public void sign_getsEmptyResponse() throws Exception {
                    /* engine= */ null,
}                + " Status from FakeWriter.\".");
        assertThrows(
                .generateCertificate(new ByteArrayInputStream(pem.getBytes(UTF_8)));
            S2AConnectionException.class,
        .that(
  @Test
  public void sign_noKeyAvailable() throws Exception {
 */
import com.google.s2a.proto.v2.SignatureAlgorithm;
                OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PKCS1_SHA384))
 *

    assertThat(verifySignature(DATA_TO_SIGN, signature, "SHA512withECDSA")).isTrue();
  public void signWithSha384_success() throws Exception {
    S2AConnectionException e =
            S2APrivateKeyMethod.convertOpenSslSignAlgToS2ASignAlg(
            S2AConnectionException.class,

      byte[] dataToSign, byte[] signature, String signatureAlgorithm) throws Exception {

import io.netty.handler.ssl.OpenSslPrivateKeyMethod;

  public void sign_algorithmNotSupported() throws Exception {
