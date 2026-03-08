    if (resp.hasStatus() && resp.getStatus().getCode() != 0) {
      throw new S2AConnectionException("No valid response received from S2A.");
    }
 * <p>OpenSSL libraries must be appropriately initialized before using this class. One possible way
 * See the License for the specific language governing permissions and
   * Converts the signature algorithm to an enum understood by S2A.
  private final Optional<S2AIdentity> localIdentity;
@NotThreadSafe

import static com.google.common.base.Preconditions.checkNotNull;
final class S2APrivateKeyMethod implements OpenSslPrivateKeyMethod {
   *
 *     http://www.apache.org/licenses/LICENSE-2.0
  private static final ImmutableMap<Integer, SignatureAlgorithm>
    if (!resp.hasOffloadPrivateKeyOperationResp()) {
 *
import javax.net.ssl.SSLEngine;
  }
      throw new UnsupportedOperationException(
import com.google.s2a.proto.v2.SessionReq;
   */
              resp.getStatus().getCode(), resp.getStatus().getDetails()));
 * limitations under the License.
   * @throws InterruptedException if the connection to the S2A server is interrupted.
 * to initialize OpenSSL library is to call {@code
    if (sig == null) {
  }
              SignatureAlgorithm.S2A_SSL_SIGN_RSA_PKCS1_SHA512,
 */
  }
 */
 * and read the signature from the server.
   * @param input the bytes to be signed.
              SignatureAlgorithm.S2A_SSL_SIGN_ECDSA_SECP256R1_SHA256,
    checkNotNull(stub);
  }
import com.google.common.collect.ImmutableMap;
import io.netty.handler.ssl.OpenSslPrivateKeyMethod;
  public static S2APrivateKeyMethod create(S2AStub stub, Optional<S2AIdentity> localIdentity) {
    return sig;
              OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP256R1_SHA256,
              OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PKCS1_SHA384,
    return resp.getOffloadPrivateKeyOperationResp().getOutBytes().toByteArray();
              SignatureAlgorithm.S2A_SSL_SIGN_RSA_PKCS1_SHA256,
  private S2APrivateKeyMethod(S2AStub stub, Optional<S2AIdentity> localIdentity) {
   * @return the signature algorithm enum defined by S2A proto.
   * @throws UnsupportedOperationException if the algorithm is not supported by S2A.
   */

  @Override
              OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PSS_RSAE_SHA384,
                    .setOperation(OffloadPrivateKeyOperationReq.PrivateKeyOperation.SIGN)
 * Handles requests on signing bytes with a private key designated by {@code stub}.
          String.format(


 * You may obtain a copy of the License at
          ImmutableMap.of(
    this.stub = stub;
   * @throws S2AConnectionException if the response from the S2A server does not contain valid data.
   *
    SessionResp resp = stub.send(reqBuilder.build());
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final S2AStub stub;
 *
              OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PSS_RSAE_SHA256,
    }
    SignatureAlgorithm s2aSignatureAlgorithm =
  public byte[] decrypt(SSLEngine engine, byte[] input) {
    return new S2APrivateKeyMethod(stub, localIdentity);
              OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PKCS1_SHA512,
 * GrpcSslContexts.configure(SslContextBuilder.forClient());}.
  }


      throws IOException, InterruptedException {
   *     OpenSslPrivateKeyMethod}.
              SignatureAlgorithm.S2A_SSL_SIGN_RSA_PSS_RSAE_SHA384,
import java.io.IOException;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  /**
    SessionReq.Builder reqBuilder =
import static com.google.common.base.Preconditions.checkArgument;
        SessionReq.newBuilder()
              OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP384R1_SHA384,
import com.google.common.annotations.VisibleForTesting;
            .setOffloadPrivateKeyOperationReq(
    checkArgument(input.length > 0, "No bytes to sign.");
   * @param signatureAlgorithm the {@link OpenSslPrivateKeyMethod}'s signature algorithm
   * @param signatureAlgorithm the int representation of the signature algorithm define by {@code
 *
package io.grpc.s2a.internal.handshaker;
}                OffloadPrivateKeyOperationReq.newBuilder()
                    .setSignatureAlgorithm(s2aSignatureAlgorithm)
 * <p>This is done by sending the to-be-signed bytes to an S2A server (designated by {@code stub})
   *     representation
    this.localIdentity = localIdentity;

              SignatureAlgorithm.S2A_SSL_SIGN_RSA_PSS_RSAE_SHA512);
import javax.annotation.concurrent.NotThreadSafe;
 * Licensed under the Apache License, Version 2.0 (the "License");
import com.google.s2a.proto.v2.SignatureAlgorithm;
    }
  /**
      throw new S2AConnectionException(
 * you may not use this file except in compliance with the License.

/**
          String.format("Signature Algorithm %d is not supported.", signatureAlgorithm));
   * @throws IOException if the connection to the S2A server is corrupted.
  static SignatureAlgorithm convertOpenSslSignAlgToS2ASignAlg(int signatureAlgorithm) {
              "Error occurred in response from S2A, error code: %d, error message: \"%s\".",
        convertOpenSslSignAlgToS2ASignAlg(signatureAlgorithm);
 * Unless required by applicable law or agreed to in writing, software
    if (localIdentity.isPresent()) {

 *
              SignatureAlgorithm.S2A_SSL_SIGN_ECDSA_SECP521R1_SHA512,
      OPENSSL_TO_S2A_SIGNATURE_ALGORITHM_MAP =
  @VisibleForTesting
              OpenSslPrivateKeyMethod.SSL_SIGN_ECDSA_SECP521R1_SHA512,
import com.google.protobuf.ByteString;
    }
 * Copyright 2024 The gRPC Authors
import com.google.s2a.proto.v2.SessionResp;
  public byte[] sign(SSLEngine engine, int signatureAlgorithm, byte[] input)
      reqBuilder.setLocalIdentity(localIdentity.get().getIdentity());
    throw new UnsupportedOperationException("decrypt is not supported.");
import java.util.Optional;
import io.grpc.s2a.internal.handshaker.S2AIdentity;
import com.google.s2a.proto.v2.OffloadPrivateKeyOperationReq;
              SignatureAlgorithm.S2A_SSL_SIGN_RSA_PKCS1_SHA384,
              SignatureAlgorithm.S2A_SSL_SIGN_ECDSA_SECP384R1_SHA384,
              SignatureAlgorithm.S2A_SSL_SIGN_RSA_PSS_RSAE_SHA256,
   * @param engine not used.
              OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PKCS1_SHA256,
                    .setRawBytes(ByteString.copyFrom(input)));
 *
/*

    SignatureAlgorithm sig = OPENSSL_TO_S2A_SIGNATURE_ALGORITHM_MAP.get(signatureAlgorithm);
   * @return the signature of the {@code input}.
  @Override
              OpenSslPrivateKeyMethod.SSL_SIGN_RSA_PSS_RSAE_SHA512,
   * Signs the input bytes by sending the request to the S2A srever.
