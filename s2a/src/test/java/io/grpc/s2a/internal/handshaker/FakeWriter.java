  FakeWriter initializePrivateKey() throws InvalidKeySpecException, NoSuchAlgorithmException,
    reader.onNext(SessionResp.getDefaultInstance());
          reader.onError(e);
                  .setDetails("Only ECDSA key algorithms are supported."))

                  .setCode(255)
    String cert2String = "";
/** A fake Writer Class to mock the behavior of S2A server. */
  }
 * you may not use this file except in compliance with the License.
    reader.onError(new IOException("Intended ERROR from FakeWriter."));
                                .setMaxTlsVersion(TLS_VERSION_1_2)))
 *
      leafCertString = FakeWriter.convertInputStreamToString(leafCert);
    ERROR_STATUS,
        .build();
    this.behavior = behavior;
                            .addCiphersuites(
                            GetTlsConfigurationResp.ClientTlsConfiguration.newBuilder()
                                .addCertificateChain(cert1String)
  }
          .setValidatePeerCertificateChainResp(
                                .setMinTlsVersion(TLS_VERSION_1_3)
                .setGetTlsConfigurationResp(
    throw new UnsupportedOperationException("onError is not supported by FakeWriter.");
import java.security.NoSuchAlgorithmException;
              SignatureAlgorithm.S2A_SSL_SIGN_ECDSA_SECP256R1_SHA256,
        } catch (IOException e) {
                        ? ValidatePeerCertificateChainResp.ValidationResult.FAILURE
                                Ciphersuite.CIPHERSUITE_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256)
          reader.onError(e);
            InputStream cert2 = classLoader.getResourceAsStream("int_cert2_ec.pem");
    reader.onCompleted();

  void sendGetTlsConfigResp() {
    }
        break;
        InputStream leafCert = classLoader.getResourceAsStream("leaf_cert_ec.pem");
    if (signatureIdentifier == null) {
    return this;

        break;
          reader.onNext(handleResponse(sessionReq));
    String signatureIdentifier =
  }
    }
            GetTlsConfigurationResp.newBuilder()
            Status.newBuilder().setCode(255).setDetails("No supported operation designated."))
    }
  }
  }
      cert2String = FakeWriter.convertInputStreamToString(cert2);
      return SessionResp.newBuilder()
      return handleValidatePeerCertificateChainReq(sessionReq.getValidatePeerCertificateChainReq());
      case EMPTY_RESPONSE:
      return SessionResp.newBuilder()
  private SessionResp handleGetTlsConfigurationReq(GetTlsConfigurationReq req)
            OffloadPrivateKeyOperationResp.newBuilder().setOutBytes(ByteString.copyFrom(signature)))

  void sendIoError() {
      cert2String = FakeWriter.convertInputStreamToString(cert2);
      signature = sig.sign();
              SignatureAlgorithm.S2A_SSL_SIGN_ECDSA_SECP384R1_SHA384,
    } catch (IOException e) {
      default:
  @CanIgnoreReturnValue
      case OK_STATUS:
                .setValidationResult(
    EMPTY_RESPONSE,
 */
          .setStatus(Status.newBuilder().setCode(255).setDetails("No Private Key available."))
          .setStatus(
      case COMPLETE_STATUS:
    if (privateKey == null) {
                        .addCertificateChain(cert2String)
  enum Behavior {
          cert1String = FakeWriter.convertInputStreamToString(cert1);
                .setClientTlsConfiguration(
  private String failureReason;
                                Ciphersuite.CIPHERSUITE_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384)
import com.google.common.collect.ImmutableMap;
  @CanIgnoreReturnValue
          .build();
import com.google.protobuf.ByteString;
        reader.onError(new S2AConnectionException("Intended ERROR from FakeWriter."));
 * See the License for the specific language governing permissions and
            InputStream leafCert = classLoader.getResourceAsStream("leaf_cert_ec.pem");
  }
        try {
                        .addCertificateChain(cert1String)
    return false;
        String leafCertString = "";

                        .setMinTlsVersion(TLS_VERSION_1_3)
    String cert1String = "";

      Signature sig = Signature.getInstance(signatureIdentifier);
    return this;
  private static final ClassLoader classLoader = FakeWriter.class.getClassLoader();
                    IOException, FileNotFoundException, UnsupportedEncodingException {
  FakeWriter setFailureReason(String failureReason) {
  }

    BAD_TLS_VERSION_RESPONSE,
import com.google.s2a.proto.v2.GetTlsConfigurationResp;
  }
import com.google.s2a.proto.v2.ValidatePeerCertificateChainResp;
    privateKey = null;
      cert1String = FakeWriter.convertInputStreamToString(cert1);
    reader.onNext(
    this.reader = reader;
        ) {
        }
        break;
  private static final ImmutableMap<SignatureAlgorithm, String>
                            Ciphersuite.CIPHERSUITE_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256)))
                            .setMaxTlsVersion(TLS_VERSION_1_3)
        reader.onNext(
      sig.initSign(privateKey);
          reader.onNext(handleResponse(sessionReq));
  }
              "SHA384withECDSA",

          leafCertString = FakeWriter.convertInputStreamToString(leafCert);
          cert2String = FakeWriter.convertInputStreamToString(cert2);
    String leafCertString = "";
    String cert1String = "";
  /** Fake behavior of S2A service. */
      return false;
                            .addCiphersuites(

                .build());
        .build();
  }

                    verificationResult == VerificationResult.FAILURE
    byte[] signature;
final class FakeWriter implements StreamObserver<SessionReq> {
      privateKey = CertificateUtils.getPrivateKey(keyInputStream);
 *

import java.io.FileNotFoundException;
  boolean isFakeWriterClosed() {
          .build();
  enum VerificationResult {
  @Override
    return SessionResp.newBuilder()
    try (
    if (verifyValidatePeerCertificateChainReq(req)

            ValidatePeerCertificateChainResp.newBuilder()
  SessionResp handleResponse(SessionReq sessionReq) throws IOException {
      return SessionResp.newBuilder()
import com.google.s2a.proto.v2.SessionResp;
import java.io.IOException;
  }
    if (req.getServerPeer().getCertificateChainCount() > 0
                        .setDetails("Intended ERROR Status from FakeWriter."))
        }
    try (
            .setGetTlsConfigurationResp(
    return SessionResp.newBuilder()
                                .addCertificateChain(leafCertString)
  @CanIgnoreReturnValue


                        .addCertificateChain(leafCertString)
              "SHA256withECDSA",
import java.io.InputStream;
                        GetTlsConfigurationResp.ClientTlsConfiguration.newBuilder()
        .setStatus(
    }
      ALGORITHM_TO_SIGNATURE_INSTANCE_IDENTIFIER =
  }
        .setValidatePeerCertificateChainResp(
      case ERROR_RESPONSE:
                    GetTlsConfigurationResp.ClientTlsConfiguration.newBuilder()
    }
        ALGORITHM_TO_SIGNATURE_INSTANCE_IDENTIFIER.get(req.getSignatureAlgorithm());
  }
              "SHA512withECDSA");
            SessionResp.newBuilder()
  }
  @CanIgnoreReturnValue
    if (sessionReq.hasOffloadPrivateKeyOperationReq()) {
                    .setClientTlsConfiguration(
          .build();
import static com.google.s2a.proto.v2.TLSVersion.TLS_VERSION_1_3;
import com.google.common.io.CharStreams;

import java.security.PrivateKey;
import java.io.InputStreamReader;

import com.google.s2a.proto.v2.OffloadPrivateKeyOperationResp;
          .setStatus(Status.newBuilder().setCode(255).setDetails(e.getMessage()))
        .setOffloadPrivateKeyOperationResp(
    return CharStreams.toString(new InputStreamReader(is, StandardCharsets.UTF_8));
          .build();
                        .addCiphersuites(
      case BAD_TLS_VERSION_RESPONSE:
  FakeWriter setReader(StreamObserver<SessionResp> reader) {
package io.grpc.s2a.internal.handshaker;
 * distributed under the License is distributed on an "AS IS" BASIS,
          .build();
  private boolean verifyValidatePeerCertificateChainReq(ValidatePeerCertificateChainReq req) {
        break;
    }
    } catch (IOException e) {
            SessionResp.newBuilder()
    ) {
  FakeWriter setVerificationResult(VerificationResult verificationResult) {


    }
        InputStream leafCert = classLoader.getResourceAsStream("leaf_cert_ec.pem");
 * limitations under the License.
import com.google.s2a.proto.v2.ValidatePeerCertificateChainReq;
                        .setClientTlsConfiguration(
    }

    FAILURE
}      return handleOffloadPrivateKeyOperationReq(sessionReq.getOffloadPrivateKeyOperationReq());
import com.google.s2a.proto.v2.Ciphersuite;
import com.google.s2a.proto.v2.GetTlsConfigurationReq;
  public void onNext(SessionReq sessionReq) {
                  .setValidationResult(ValidatePeerCertificateChainResp.ValidationResult.SUCCESS))
  private VerificationResult verificationResult = VerificationResult.UNSPECIFIED;
    COMPLETE_STATUS,
        .build();
    UNSPECIFIED,
      return true;
        String cert2String = "";
                        : ValidatePeerCertificateChainResp.ValidationResult.UNSPECIFIED)
                    GetTlsConfigurationResp.newBuilder()
            .build());
              SignatureAlgorithm.S2A_SSL_SIGN_ECDSA_SECP521R1_SHA512,
  FakeWriter setBehavior(Behavior behavior) {
 * Copyright 2024 The gRPC Authors
    return fakeWriterClosed;
      case ERROR_STATUS:
  private StreamObserver<SessionResp> reader;
import java.nio.charset.StandardCharsets;
    try {


    if (sessionReq.hasGetTlsConfigurationReq()) {
                            Ciphersuite.CIPHERSUITE_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384)
          reader.onError(e);
        reader.onNext(SessionResp.getDefaultInstance());
                        .setCode(1)
                            .addCertificateChain(cert1String)
        InputStream cert2 = classLoader.getResourceAsStream("int_cert2_ec.pem");
    ) {
import java.io.UnsupportedEncodingException;
 * Unless required by applicable law or agreed to in writing, software
        }
    return SessionResp.newBuilder()
    if (sessionReq.hasValidatePeerCertificateChainReq()) {

        } catch (IOException e) {
 *
              Status.newBuilder()
import com.google.s2a.proto.v2.OffloadPrivateKeyOperationReq;
  }
                        .addCiphersuites(
          .setStatus(
    OK_STATUS,
      reader.onError(e);
                            .setMinTlsVersion(TLS_VERSION_1_3)
      return handleGetTlsConfigurationReq(sessionReq.getGetTlsConfigurationReq());
 *     http://www.apache.org/licenses/LICENSE-2.0
  public void onError(Throwable t) {
  FakeWriter resetPrivateKey() {
import com.google.s2a.proto.v2.ConnectionSide;
                                Ciphersuite
                        .setMaxTlsVersion(TLS_VERSION_1_3)
    if (!req.getConnectionSide().equals(ConnectionSide.CONNECTION_SIDE_CLIENT)) {
    }
/*
        try (
    SUCCESS,
        InputStream cert1 = classLoader.getResourceAsStream("int_cert1_ec.pem");

                            .addCertificateChain(leafCertString)
    return this;
                            Ciphersuite.CIPHERSUITE_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256)
        String cert1String = "";
    return SessionResp.newBuilder()
                    Status.newBuilder()

import io.grpc.stub.StreamObserver;
    } catch (Exception e) {
          ImmutableMap.of(
      return SessionResp.newBuilder()
                                .CIPHERSUITE_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256)))
                            .addCiphersuites(
                GetTlsConfigurationResp.newBuilder()
      return true;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
    ) {
    return this;
    }
import static com.google.s2a.proto.v2.TLSVersion.TLS_VERSION_1_2;

              ValidatePeerCertificateChainResp.newBuilder()
    ERROR_RESPONSE,
                            .addCertificateChain(cert2String)
  void sendUnexpectedResponse() {
import java.security.Signature;
        && !req.getServerPeer().getServerHostname().isEmpty()) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    String cert2String = "";
  }
  }
        InputStream cert2 = classLoader.getResourceAsStream("int_cert2_ec.pem");

  private boolean fakeWriterClosed = false;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        SessionResp.newBuilder()
    }
  }
            InputStream cert1 = classLoader.getResourceAsStream("int_cert1_ec.pem");
    }

    String leafCertString = "";
  private SessionResp handleOffloadPrivateKeyOperationReq(OffloadPrivateKeyOperationReq req) {
                  .setDetails("No TLS configuration for the server side."))
        try {
    fakeWriterClosed = true;
  @Override
        reader.onNext(
                                .addCertificateChain(cert2String)
  }
      leafCertString = FakeWriter.convertInputStreamToString(leafCert);
      cert1String = FakeWriter.convertInputStreamToString(cert1);
        reader.onCompleted();
        .build();
        && verificationResult == VerificationResult.SUCCESS) {
      throws IOException {
  private SessionResp handleValidatePeerCertificateChainReq(ValidatePeerCertificateChainReq req) {
    }
    return this;
 * You may obtain a copy of the License at
        } catch (IOException e) {

    }
  public static String convertInputStreamToString(InputStream is) throws IOException {
    if (req.getMode() != ValidatePeerCertificateChainReq.VerificationMode.UNSPECIFIED) {
              Status.newBuilder()
      sig.update(req.getRawBytes().toByteArray());
    return this;
                .build());
  @Override
        InputStream keyInputStream = classLoader.getResourceAsStream("leaf_key_ec.pem");
        InputStream cert1 = classLoader.getResourceAsStream("int_cert1_ec.pem");
        .setGetTlsConfigurationResp(
                  .setCode(255)
                .setValidationDetails(failureReason))
  private PrivateKey privateKey;
      return SessionResp.newBuilder()

    }
    this.verificationResult = verificationResult;
import java.security.spec.InvalidKeySpecException;
  private Behavior behavior = Behavior.OK_STATUS;
import com.google.s2a.proto.v2.Status;

    try (
                        .addCiphersuites(
  }
    switch (behavior) {
    this.failureReason = failureReason;
  @CanIgnoreReturnValue
    if (req.getClientPeer().getCertificateChainCount() > 0) {
  public void onCompleted() {
        break;
import io.grpc.util.CertificateUtils;
                .setStatus(

import com.google.s2a.proto.v2.SignatureAlgorithm;
  }
      reader.onError(e);
        break;
  @CanIgnoreReturnValue
import com.google.s2a.proto.v2.SessionReq;
