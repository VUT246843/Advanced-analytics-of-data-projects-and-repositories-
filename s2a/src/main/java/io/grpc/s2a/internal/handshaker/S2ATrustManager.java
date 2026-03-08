    SessionReq.Builder reqBuilder =
              .setServerHostname(hostname));
    this.stub = stub;
      resp = stub.send(reqBuilder.build());
    return derChain.build();
  /**
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
    return new S2ATrustManager(stub, hostname, localIdentity);
          ValidatePeerCertificateChainReq.ClientPeer.newBuilder()
    SessionResp resp;
  private void checkPeerTrusted(X509Certificate[] chain, boolean isCheckingClientCertificateChain)
   * from S2A on the fly about which to use to verify a given chain.
    if (isCheckingClientCertificateChain) {
      throw new CertificateException("Failed to send request to S2A.", e);
    checkNotNull(stub);


      throw new CertificateException(
 * You may obtain a copy of the License at
    checkPeerTrusted(chain, /* isCheckingClientCertificateChain= */ false);
      S2AStub stub, String hostname, Optional<S2AIdentity> localIdentity) {
   * @throws CertificateException if the certificate chain is not trusted by this TrustManager.
   *
import java.security.cert.X509Certificate;

@NotThreadSafe
    }
  public void checkClientTrusted(X509Certificate[] chain, String authType)

    } else {
   * @throws CertificateException if the certificate chain is not trusted by this TrustManager.
   * @param authType the authentication type based on the client certificate
import javax.annotation.concurrent.NotThreadSafe;
   *     parameter.
import io.grpc.s2a.internal.handshaker.S2AIdentity;
    }
      validatePeerCertificateChainReq.setClientPeer(
}   * @throws IllegalArgumentException if null or zero-length chain is passed in for the chain

   */
 * Licensed under the Apache License, Version 2.0 (the "License");
      throw new CertificateException("No valid response received from S2A.");
  public void checkServerTrusted(X509Certificate[] chain, String authType)

  @Override
  }
    }
          String.format(
  private final String hostname;
    }
final class S2ATrustManager implements X509TrustManager {

 * limitations under the License.
   */
      validatePeerCertificateChainReq.setServerPeer(
   * Validates the given certificate chain provided by the peer.
  /**
   */

   * @return null.

    checkArgument(chain.length > 0, "Certificate chain has zero certificates.");
      throw new CertificateException(validationResult.getValidationDetails());
   *
    if (!resp.hasValidatePeerCertificateChainResp()) {
    } catch (IOException e) {

    checkNotNull(chain);
import com.google.common.collect.ImmutableList;
  private S2ATrustManager(S2AStub stub, String hostname, Optional<S2AIdentity> localIdentity) {
    }
import com.google.s2a.proto.v2.SessionResp;
   * Returns null because the accepted issuers are held in S2A and this class receives decision made
import java.security.cert.CertificateException;
   *
    checkPeerTrusted(chain, /* isCheckingClientCertificateChain= */ true);
 * See the License for the specific language governing permissions and
      derChain.add(ByteString.copyFrom(certificate.getEncoded()));


import java.io.IOException;

  }
    this.hostname = hostname;
 *
    ValidatePeerCertificateChainReq.Builder validatePeerCertificateChainReq =
import com.google.s2a.proto.v2.ValidatePeerCertificateChainReq;
  @Override
        != ValidatePeerCertificateChainResp.ValidationResult.SUCCESS) {
import java.util.Optional;
  }
 * Copyright 2024 The gRPC Authors

    if (resp.hasStatus() && resp.getStatus().getCode() != 0) {

              .addAllCertificateChain(certificateChainToDerChain(chain)));
 *     http://www.apache.org/licenses/LICENSE-2.0
import com.google.protobuf.ByteString;
              resp.getStatus().getCode(), resp.getStatus().getDetails()));
    this.localIdentity = localIdentity;
import com.google.s2a.proto.v2.ValidatePeerCertificateChainResp;
    }
      Thread.currentThread().interrupt();
  public X509Certificate @Nullable [] getAcceptedIssuers() {
    ImmutableList.Builder<ByteString> derChain = ImmutableList.<ByteString>builder();
import java.security.cert.CertificateEncodingException;
  private final S2AStub stub;
  }
      reqBuilder.setLocalIdentity(localIdentity.get().getIdentity());
        ValidatePeerCertificateChainReq.newBuilder().setMode(VerificationMode.UNSPECIFIED);
  private static ImmutableList<ByteString> certificateChainToDerChain(X509Certificate[] chain)
    checkNotNull(hostname);
    } catch (InterruptedException e) {
 *
      throw new CertificateException("Failed to send request to S2A.", e);
 *
import static com.google.common.base.Preconditions.checkArgument;
    if (validationResult.getValidationResult()
  private final Optional<S2AIdentity> localIdentity;
  static S2ATrustManager createForClient(
  @Override
    ValidatePeerCertificateChainResp validationResult = resp.getValidatePeerCertificateChainResp();
import javax.net.ssl.X509TrustManager;
    if (localIdentity.isPresent()) {
import static com.google.common.base.Preconditions.checkNotNull;
      throws CertificateEncodingException {
import com.google.s2a.proto.v2.SessionReq;
  }
import org.checkerframework.checker.nullness.qual.Nullable;
   *     parameter.
    return null;
      throws CertificateException {
  /**
   * Validates the given certificate chain provided by the peer.
 * Unless required by applicable law or agreed to in writing, software
   * @throws IllegalArgumentException if null or zero-length chain is passed in for the chain
              "Error occurred in response from S2A, error code: %d, error message: %s.",
 * you may not use this file except in compliance with the License.
          ValidatePeerCertificateChainReq.ServerPeer.newBuilder()
/*
   * @param chain the peer certificate chain
   * @param chain the peer certificate chain
/** Offloads verification of the peer certificate chain to S2A. */
    for (X509Certificate certificate : chain) {
   * @param authType the authentication type based on the client certificate
 */
    try {
      throws CertificateException {
              .addAllCertificateChain(certificateChainToDerChain(chain))
        SessionReq.newBuilder().setValidatePeerCertificateChainReq(validatePeerCertificateChainReq);
      throws CertificateException {
  }
import com.google.s2a.proto.v2.ValidatePeerCertificateChainReq.VerificationMode;

package io.grpc.s2a.internal.handshaker;
  }
