        OpenSslContextOption.PRIVATE_KEY_METHOD, S2APrivateKeyMethod.create(stub, localIdentity));
   * @return a {@link SslContext} object.
    }
    tlsVersions =
                    GetTlsConfigurationReq.newBuilder()
      SslContextBuilder sslContextBuilder)
          CertificateException,
import java.security.cert.CertificateException;
import io.grpc.s2a.internal.handshaker.S2AIdentity;
package io.grpc.s2a.internal.handshaker;
        CertificateFactory.getInstance("X509")
      S2AStub stub, String targetName, Optional<S2AIdentity> localIdentity)
    checkNotNull(stub, "stub should not be null.");
 *
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
        stub.send(
            .generateCertificate(new ByteArrayInputStream(certificate.getBytes(UTF_8)));
import com.google.s2a.proto.v2.GetTlsConfigurationResp;
    SslContext sslContext = sslContextBuilder.build();
      throws CertificateException,
    } catch (IOException | InterruptedException e) {
    GetTlsConfigurationResp.ClientTlsConfiguration clientTlsConfiguration;
      throws CertificateException,
import java.security.cert.X509Certificate;

    SSLSessionContext sslSessionContext = sslContext.sessionContext();
          String.format(
import io.netty.handler.ssl.SslContextBuilder;

      clientTlsConfiguration = getClientTlsConfigurationFromS2A(stub, localIdentity);
    ImmutableSet<String> tlsVersions;
}

          NoSuchAlgorithmException,

 * You may obtain a copy of the License at
    return resp.getGetTlsConfigurationResp().getClientTlsConfiguration();
                .setGetTlsConfigurationReq(
import java.io.IOException;

    sslContextBuilder.trustManager(
      throw new S2AConnectionException(

    sslContextBuilder.keyManager(createKeylessManager(clientTlsConfiguration));
   * Creates {@link SslContext} objects for client with TLS configurations from S2A server.
    KeyManager[] keyManagers =
  private static void configureSslContextWithClientTlsConfiguration(
      throw new GeneralSecurityException("Failed to get client TLS configuration from S2A.", e);
    if (resp.hasStatus() && resp.getStatus().getCode() != 0) {
    }
          UnrecoverableKeyException,
import io.netty.handler.ssl.OpenSslContextOption;

      throw new S2AConnectionException(
 * you may not use this file except in compliance with the License.
    SslContextBuilder sslContextBuilder =
  /**
      S2AStub stub, Optional<S2AIdentity> localIdentity) throws IOException, InterruptedException {
    }
import java.security.UnrecoverableKeyException;
    SessionResp resp =
  }
    }
 * Copyright 2024 The gRPC Authors
            clientTlsConfiguration.getMinTlsVersion(), clientTlsConfiguration.getMaxTlsVersion());
    // Use the smallest possible value for cache size.
    try {

   * @param stub the {@link S2AStub} to talk to the S2A server.
  }
import io.grpc.netty.GrpcSslContexts;
/** Creates {@link SslContext} objects with TLS configurations from S2A server. */
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
import javax.net.ssl.KeyManager;
          KeyStoreException,
  private SslContextFactory() {}

      throws CertificateException {
          "Set of TLS versions received from S2A server is empty or not supported.");
      throw new S2AConnectionException(
import com.google.common.collect.ImmutableSet;
    return sslContext;
          GeneralSecurityException {
            .sessionCacheSize(1)
        ProtoUtil.buildTlsProtocolVersionSet(
    if (keyManagers == null || keyManagers.length == 0) {
    if (authMechanism.isPresent()) {
    // The Provider is by default OPENSSL. No need to manually set it.
      reqBuilder.addAuthenticationMechanisms(authMechanism.get());
          UnrecoverableKeyException {
      OpenSslSessionContext openSslSessionContext = (OpenSslSessionContext) sslSessionContext;
  private static X509Certificate convertStringToX509Cert(String certificate)
        new X509Certificate[clientTlsConfiguration.getCertificateChainCount()];
    configureSslContextWithClientTlsConfiguration(clientTlsConfiguration, sslContextBuilder);
    checkNotNull(stub, "stub should not be null.");
      GetTlsConfigurationResp.ClientTlsConfiguration clientTlsConfiguration)
    if (tlsVersions.isEmpty()) {
    }
import java.security.NoSuchAlgorithmException;
          NoSuchAlgorithmException,
    return (X509Certificate)
   *
            .sessionTimeout(0);
   * @param targetName the {@link String} of the server that this client makes connection to.
import java.io.ByteArrayInputStream;
 * Unless required by applicable law or agreed to in writing, software
              "response from S2A server has ean error %d with error message %s.",
    // Use the default value for timeout.
                .build());
            reqBuilder
  }
import io.netty.handler.ssl.SslContext;
      throws IOException,
import java.security.KeyStoreException;
        GetAuthenticationMechanisms.getAuthMechanism(localIdentity,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
    SessionReq.Builder reqBuilder = SessionReq.newBuilder();
                        .setConnectionSide(ConnectionSide.CONNECTION_SIDE_CLIENT))
      throw new IllegalStateException("No key managers created.");
  static SslContext createForClient(
          NoSuchAlgorithmException,
    if (!resp.getGetTlsConfigurationResp().hasClientTlsConfiguration()) {
      certificates[i] = convertStringToX509Cert(clientTlsConfiguration.getCertificateChain(i));
   * @throws IOException if an unexpected response from S2A server is received.
import io.netty.handler.ssl.OpenSslSessionContext;
    for (int i = 0; i < clientTlsConfiguration.getCertificateChainCount(); ++i) {
      openSslSessionContext.setSessionCacheEnabled(false);
import com.google.s2a.proto.v2.AuthenticationMechanism;
import static com.google.common.base.Preconditions.checkNotNull;
    sslContextBuilder.protocols(tlsVersions);
import com.google.s2a.proto.v2.SessionResp;
        GetAuthenticationMechanisms.TOKEN_MANAGER);
import java.util.Optional;
final class SslContextFactory {
    if (sslSessionContext instanceof OpenSslSessionContext) {
    return keyManagers[0];
    }
          InterruptedException,
        S2ATrustManager.createForClient(stub, targetName, localIdentity));
          KeyStoreException,
              resp.getStatus().getCode(), resp.getStatus().getDetails()));
  }
  private static GetTlsConfigurationResp.ClientTlsConfiguration getClientTlsConfigurationFromS2A(
import com.google.s2a.proto.v2.SessionReq;

/*
      GetTlsConfigurationResp.ClientTlsConfiguration clientTlsConfiguration,
import java.security.GeneralSecurityException;
  }
          IOException,
 * See the License for the specific language governing permissions and
import com.google.s2a.proto.v2.GetTlsConfigurationReq;
 * limitations under the License.
          "Response from S2A server does NOT contain ClientTlsConfiguration.");
   */
import com.google.s2a.proto.v2.ConnectionSide;

      reqBuilder.setLocalIdentity(localIdentity.get().getIdentity());

          UnrecoverableKeyException {
  private static KeyManager createKeylessManager(
   *     Will use default identity if empty.
    X509Certificate[] certificates =
    sslContextBuilder.option(
   * @throws NullPointerException if either {@code stub} or {@code targetName} is null.
   * @param localIdentity the {@link S2AIdentity} that should be used when talking to S2A server.
import static java.nio.charset.StandardCharsets.UTF_8;
import io.netty.handler.ssl.OpenSslX509KeyManagerFactory;
import java.security.cert.CertificateFactory;
 *
          KeyStoreException,
import javax.net.ssl.SSLSessionContext;
 */
    if (localIdentity.isPresent()) {
   * @throws InterruptedException if {@code stub} is closed.
    checkNotNull(targetName, "targetName should not be null on client side.");
    }
    Optional<AuthenticationMechanism> authMechanism =
        GrpcSslContexts.configure(SslContextBuilder.forClient())
        OpenSslX509KeyManagerFactory.newKeyless(certificates).getKeyManagers();
          IOException,


 * Licensed under the Apache License, Version 2.0 (the "License");
