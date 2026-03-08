    }
    return authority;

              X509Certificate[].class, String.class, SSLEngine.class);
 *
 * you may not use this file except in compliance with the License.

    try {
      // https://www.rfc-editor.org/rfc/rfc7540#section-8.1.2.3
      // along with checkServerTrusted.
import static com.google.common.base.Preconditions.checkNotNull;
    Status peerVerificationStatus;
  }
    if (portNumberSeperatorColonIndex > closingSquareBracketIndex) {
                      + " is not available");
      // Per-rpc authority overriding via call options will be disallowed.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and
      peerVerificationStatus = Status.OK;

            x509ExtendedTrustManager, x509PeerCertificates, "UNKNOWN", sslEngineWrapper);
    this.sslEngine = checkNotNull(sslEngine, "sslEngine");
    // The typecasting of Certificate to X509Certificate should work because this method will only
    int portNumberSeperatorColonIndex = authority.lastIndexOf(':');
      x509PeerCertificates[i] = (X509Certificate) peerCertificates[i];
    } catch (SSLPeerUnverifiedException | CertificateException | InvocationTargetException
    } catch (ClassNotFoundException e) {
    Certificate[] peerCertificates = sslEngine.getSession().getPeerCertificates();
final class X509AuthorityVerifier implements AuthorityVerifier {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    checkServerTrustedMethod.invoke(
import io.grpc.internal.AuthorityVerifier;
    Method method = null;
  @Override
/*
    SSLEngine sslEngineWrapper = new ProtocolNegotiators.SslEngineWrapper(sslEngine, authority);
    X509Certificate[] x509PeerCertificates = new X509Certificate[peerCertificates.length];
    }
    if (checkServerTrustedMethod == null) {
 *
 */
    int closingSquareBracketIndex = authority.lastIndexOf(']');
      // Because the authority pseudo-header can contain a port number:
    }
  public X509AuthorityVerifier(SSLEngine sslEngine, X509TrustManager x509ExtendedTrustManager) {
    checkServerTrustedMethod = method;
  }
  }
  private String removeAnyPortNumber(String authority) {
import java.lang.reflect.Method;
      peerVerificationStatus = Status.UNAVAILABLE.withDescription(
import java.lang.reflect.InvocationTargetException;
    return peerVerificationStatus;
    if (x509ExtendedTrustManager == null) {
                      authority)).withCause(e);
              Class.forName("javax.net.ssl.X509ExtendedTrustManager");
      return Status.UNAVAILABLE.withDescription(

import javax.net.ssl.SSLEngine;
import io.grpc.Status;
  private void verifyAuthorityAllowedForPeerCert(String authority)
             | IllegalAccessException | IllegalStateException e) {
import java.security.cert.X509Certificate;
      throw new IllegalStateException("checkServerTrustedMethod not found");
 * limitations under the License.
    for (int i = 0; i < peerCertificates.length; i++) {
import javax.net.ssl.SSLPeerUnverifiedException;
      return authority.substring(0, portNumberSeperatorColonIndex);
              "Can't allow authority override in rpc when X509ExtendedTrustManager"
import javax.annotation.Nonnull;
          throws SSLPeerUnverifiedException, CertificateException, InvocationTargetException,
  private final X509TrustManager x509ExtendedTrustManager;

  }
              String.format("Peer hostname verification during rpc failed for authority '%s'",
import javax.net.ssl.X509TrustManager;
  }
import java.security.cert.CertificateException;
  public Status verifyAuthority(@Nonnull String authority) {
      method = x509ExtendedTrustManagerClass.getMethod("checkServerTrusted",
    } catch (NoSuchMethodException e) {
          IllegalAccessException {
import java.security.cert.Certificate;

 *
      verifyAuthorityAllowedForPeerCert(removeAnyPortNumber(authority));

  private static final Method checkServerTrustedMethod;

    }
      Class<?> x509ExtendedTrustManagerClass =
 * Copyright 2025 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software
      // Should never happen since X509ExtendedTrustManager was introduced in Android API level 24
 *     http://www.apache.org/licenses/LICENSE-2.0
    try {
package io.grpc.netty;

 * Licensed under the Apache License, Version 2.0 (the "License");

  private final SSLEngine sslEngine;
 * You may obtain a copy of the License at
    }
    this.x509ExtendedTrustManager = x509ExtendedTrustManager;
}
    // be called when using TLS and thus X509.
  static {
    }
