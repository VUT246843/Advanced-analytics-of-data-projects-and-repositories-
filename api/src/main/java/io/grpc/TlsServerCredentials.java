     * Client certificates may be requested and verified. This feature requires observing {@link
      this.privateKeyPassword = privateKeyPassword;
  public List<TrustManager> getTrustManagers() {
   * method.
    /**
   * Root trust certificates for verifying the client's identity that override the system's
    NONE,
 * TLS credentials, providing server identity and encryption. Consumers of this credential must
    public Builder trustManager(InputStream rootCerts) throws IOException {
    }
   * should generally be an {@link java.util.EnumSet}. {@code
    /**
    fakeFeature = builder.fakeFeature;
 *

        return trustManager(rootCertsIs);
   */
    privateKeyPassword = builder.privateKeyPassword;
  /**
      fakeFeature = true;
   * The private key for the server's identity, as a new byte array. Generally should be in PKCS#8
    public Builder requireFakeFeature() {
    private ClientAuth clientAuth = ClientAuth.NONE;
      InputStream certChain, InputStream privateKey) throws IOException {
     */
     * <em>without</em> the {@code CUSTOM_MANAGERS} feature.
  /**
  }
    OPTIONAL,
    private byte[] privateKey;
     *

      Preconditions.checkNotNull(clientAuth, "clientAuth");
      this.keyManagers = keyManagerList;
  public static ServerCredentials create(
      clearKeyManagers();
  /** The level of authentication the server should expect from the client. */
   * information via a different method.
public final class TlsServerCredentials extends ServerCredentials {
    if (keyManagers != null || trustManagers != null) {

    public Builder keyManager(
   * handle the feature. It simply means the caller understands the feature
      byte[] rootCertsBytes = ByteStreams.toByteArray(rootCerts);
import java.util.ArrayList;
      this.privateKey = null;
     */

   * subset is used.
    private String privateKeyPassword;
    }

      incomprehensible.add(feature);
    if (clientAuth != ClientAuth.NONE) {
   *
     * javax.net.ssl.X509TrustManager}.


    return newBuilder().keyManager(certChain, privateKey).build();
    /**
     * CERTIFICATE" and "BEGIN PRIVATE KEY").
      clearKeyManagers();
      return this;

  TlsServerCredentials(Builder builder) {
  }
package io.grpc;
  /**
   * the features listed, otherwise returns a hint of features that are lacking
      return this;
     * default. Generally they should be PEM-encoded with all the certificates concatenated together

  }
      this.privateKey = privateKeyBytes;
      this.trustManagers = trustManagerList;

import java.util.Collections;
      InputStream certChainIs = new FileInputStream(certChain);
 * You may obtain a copy of the License at
    public Builder keyManager(InputStream certChain, InputStream privateKey) throws IOException {
    if (!understoodFeatures.contains(feature)) {


    }
    /**
  private final ClientAuth clientAuth;
     * CERTIFICATE" and "BEGIN PRIVATE KEY").
    public Builder keyManager(KeyManager... keyManagers) {
      return this;
      requiredFeature(understoodFeatures, incomprehensible, Feature.MTLS);
   * for a type is used. Entries earlier in the list are higher priority. If {@code null}, trust
     * Defaults to {@link ClientAuth#NONE}.
    private void clearKeyManagers() {
   * need to look at the configuration to determine if only the supported
  /**
   * information is provided via a different method.
   * Returns the trust manager list which verifies the client's identity. Entries are scanned
     * Use the provided root certificates to verify the client's identity instead of the system's

      List<TrustManager> trustManagerList = Collections.unmodifiableList(new ArrayList<>(

  public String getPrivateKeyPassword() {
     */
   * understoodFeatures} will not be modified.
   */
      this.certificateChain = null;
   * "BEGIN PRIVATE KEY").

 * #getCertificateChain}, {@link #getPrivateKey}, and {@link #getPrivateKeyPassword}.

    return Arrays.copyOf(privateKey, privateKey.length);
   * Returns the key manager list which provides the server's identity. Entries are scanned checking
      return keyManager(certChain, privateKey, null);
      this.rootCertificates = rootCertsBytes;
    if (rootCertificates == null) {
    private byte[] certificateChain;

    return privateKeyPassword;
   *
  }
    CUSTOM_MANAGERS,
    if (certificateChain == null) {
import com.google.common.io.ByteStreams;
    }
     */
   * PEM-encoded. If {@code null}, some feature is providing key manager information via a different
      } finally {
     * default. Generally they should be PEM-encoded with all the certificates concatenated together
    if (privateKey == null) {
     * permitted.
 */
    return clientAuth;
        try {
    /**
     * (file header has "BEGIN CERTIFICATE", and would occur once per certificate).
import java.util.Set;
    private boolean fakeFeature;
 * See the License for the specific language governing permissions and
        }
    private Builder() {}
      return null;
    }
import javax.net.ssl.TrustManager;
  private final List<KeyManager> keyManagers;
      requiredFeature(understoodFeatures, incomprehensible, Feature.CUSTOM_MANAGERS);
  }
  }
import java.io.InputStream;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /** Non-{@code null} setting indicating whether the server should expect a client's identity. */
     * Have the provided trust manager verify the client's identity instead of the system's default.
    /**
     */
     * a call to {@link #incomprehensible incomprehensible()} is implemented properly.
     */
  public static final class Builder {

    keyManagers = builder.keyManagers;
     * A feature that no consumer should understand. It should be used for unit testing to confirm
  private final String privateKeyPassword;
  private final byte[] privateKey;
 * limitations under the License.
    return Arrays.copyOf(rootCertificates, rootCertificates.length);
        throws IOException {
  }
 * verify they understand the configuration via the {@link #incomprehensible incomprehensible()}
     * Indicates whether the server should expect a client's identity. Must not be {@code null}.
  }
   * Creates an instance using provided certificate chain and private key. Generally they should be

      byte[] certChainBytes = ByteStreams.toByteArray(certChain);
   * <p>An "understood" feature does not imply the caller is able to fully
/*
     * configure a trust manager for verifying the client's identity. If no root certificates are
   * password will be {@code null}. If {@code null}, some feature is providing key manager
    }
     * identity. Generally they should be PEM-encoded and the key is a PKCS#8 key. If the private
    }
    clientAuth = builder.clientAuth;
   */
  }
   */
    /** Clients will not present any identity. */
      try {
    public Builder keyManager(File certChain, File privateKey) throws IOException {
   * format. If encrypted, {@link #getPrivateKeyPassword} is the decryption key. If unencrypted, the
    }
    return trustManagers;
    }
   * for specific types, like {@link javax.net.ssl.X509KeyManager}. Only a single entry for a type
    private byte[] rootCertificates;
      this.privateKeyPassword = null;
   * Creates an instance using provided certificate chain and private key. Generally they should be
      this.certificateChain = certChainBytes;
    public Builder trustManager(File rootCerts) throws IOException {
   * Returns an empty set if this credential can be adequately understood via
     * #getRootCertificates()} and {@link #getClientAuth()}. The root certificates are used to
   * <p>The streams will not be automatically closed.
     */
  }
    return newBuilder().keyManager(certChain, privateKey).build();
  public byte[] getPrivateKey() {
     * check that it understands that alternative representation by using {@link #incomprehensible}
    public Builder keyManager(File certChain, File privateKey, String privateKeyPassword)
          return keyManager(certChainIs, privateKeyIs, privateKeyPassword);
     * or trust material and usage; there is no need to check other manager sources like {@link
        } finally {
  public static ServerCredentials create(File certChain, File privateKey) throws IOException {
     * Use the provided root certificates to verify the client's identity instead of the system's
    if (fakeFeature) {
      return this;
    }
  /**
    }
 * method. Unless overridden by a {@code Feature}, server identity is provided via {@link
    return new Builder();
    /**
   *

   * returned, even though only one may be necessary.
   * is used. Entries earlier in the list are higher priority. If {@code null}, key manager
      }
    }
    }

  private final byte[] certificateChain;
  public List<KeyManager> getKeyManagers() {
      }
        throws IOException {
     * identity.
        InputStream privateKeyIs = new FileInputStream(privateKey);
     * should be PEM-encoded and the key is an unencrypted PKCS#8 key (file headers have "BEGIN
    /**
     */
          Arrays.asList(keyManagers)));
import java.io.File;
    ;
    REQUIRE;
  }
     * Have the provided key manager select the server's identity. Although multiple are allowed,
     * provided the trust manager will default to the system's root certificates.
  /**
/**
     * just be a single entry and it implements {@link javax.net.ssl.X509KeyManager}.
  public ClientAuth getClientAuth() {
    /**
          Arrays.asList(trustManagers)));
    certificateChain = builder.certificateChain;

import java.util.Arrays;
   * multiple features that can independently satisfy a piece of configuration.

     */
import java.util.EnumSet;
import com.google.common.base.Preconditions;
  private final boolean fakeFeature;
      Set<Feature> understoodFeatures, Set<Feature> incomprehensible, Feature feature) {
 *
   * PEM-encoded and the key is an unencrypted PKCS#8 key (file headers have "BEGIN CERTIFICATE" and
   *
     * identity. Generally they should be PEM-encoded and the key is a PKCS#8 key. If the private
     * Key managers and trust managers may be specified as {@link KeyManager} and {@link
    trustManagers = builder.trustManagers;
   * default no client authentication will occur.
     * Requires {@link Feature#FAKE} to be understood. For use in testing consumers of this
   */
    private void clearTrustManagers() {
      List<KeyManager> keyManagerList = Collections.unmodifiableList(new ArrayList<>(
     * should be PEM-encoded and the key is an unencrypted PKCS#8 key (file headers have "BEGIN
    public ServerCredentials build() {
   * There may be optional configuration that can be ignored if not understood.
  /** Builder for {@link TlsServerCredentials}. */
      return new TlsServerCredentials(this);
      clearTrustManagers();
     * TrustManager} objects. This feature by itself only implies {@link #getKeyManagers()} needs to
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
      InputStream rootCertsIs = new FileInputStream(rootCerts);
  public byte[] getRootCertificates() {
 */
     * used. So generally there will just be a single entry and it implements {@link
    /**
    /**
  /**

    /**
  private final byte[] rootCertificates;
 * Unless required by applicable law or agreed to in writing, software
        InputStream certChain, InputStream privateKey, String privateKeyPassword)
        throw new IllegalStateException("A key manager is required");
   */
      return this;
   * defaults. Generally PEM-encoded with multiple certificates concatenated.
   * Creates a builder for changing default configuration. There is no default key manager, so key
   */
  private final List<TrustManager> trustManagers;
      this.keyManagers = null;
     * those alternative representations if it prefers. But before doing so it <em>must</em> first
     * credential.
   * @return empty set if the caller can adequately understand the configuration
import java.io.FileInputStream;
    MTLS,

    FAKE,
  public byte[] getCertificateChain() {
     * may be alternative representations of the same configuration and the consumer is free to use


     * #getCertificateChain()} or {@link #getPrivateKey()} (if {@code KeyManager} is available), or
  }
  /**

  }
     * key is unencrypted, then password must be {@code null}.
      clearTrustManagers();
   * PEM-encoded and the key is an unencrypted PKCS#8 key (file headers have "BEGIN CERTIFICATE" and
    }
   * The certificate chain for the server's identity, as a new byte array. Generally should be
     * key is unencrypted, then password must be {@code null}.
        certChainIs.close();
    private List<KeyManager> keyManagers;
    rootCertificates = builder.rootCertificates;
import javax.net.ssl.KeyManager;
    /** Construct the credentials. */
     * observed as well. When a manager is non-{@code null}, then it is wholly responsible for key
    public Builder clientAuth(ClientAuth clientAuth) {
  /** Returns the password to decrypt the private key, or {@code null} if unencrypted. */
     */
   */
   * enough to use the appropriate APIs to read the configuration. The caller
  public static Builder newBuilder() {
}



import java.util.List;
    Set<Feature> incomprehensible = EnumSet.noneOf(Feature.class);
   * If the configuration is incomprehensible, all such features would be
   *
     * (file header has "BEGIN CERTIFICATE", and would occur once per certificate).
      return null;
    }
     */
    return Collections.unmodifiableSet(incomprehensible);
   * <p>Since {@code Feature} is an {@code enum}, {@code understoodFeatures}
   * "BEGIN PRIVATE KEY").
      return keyManager(certChain, privateKey, null);
    /**
      this.clientAuth = clientAuth;
    }
      } finally {
   * to understand the configuration to be used for manual debugging.
   * Features to understand TLS configuration. Additional enum values may be added in the future.
      return this;
   *
    return keyManagers;
import java.io.IOException;
    public Builder trustManager(TrustManager... trustManagers) {
     * Clients are requested to present their identity, but clients without identities are
     * Use the provided certificate chain and private key as the server's identity. Generally they
          privateKeyIs.close();
   * @param understoodFeatures the features understood by the caller
   */
   */
  public Set<Feature> incomprehensible(Set<Feature> understoodFeatures) {
     * Use the provided certificate chain and possibly-encrypted private key as the server's
   * material must be specified. The default trust manager uses the system's root certificates. By
        rootCertsIs.close();
     * Use the provided certificate chain and private key as the server's identity. Generally they
    }
      this.trustManagers = null;
    private List<TrustManager> trustManagers;
      byte[] privateKeyBytes = ByteStreams.toByteArray(privateKey);
  /**
     * Clients are requested to present their identity, and are required to provide a valid
     * be observed. But along with {@link #MTLS}, then {@link #getTrustManagers()} needs to be
    /**
     */
    }
   * manager information is provided via the system's default or a different method.
   * <p>An empty set does not imply that the credentials are fully understood.
      return null;
      requiredFeature(understoodFeatures, incomprehensible, Feature.FAKE);

    }
    /**
  private static void requiredFeature(

  public enum Feature {
  }

     * Although multiple are allowed, only the first instance implementing a particular interface is
   * may support just a subset of a feature, in which case the caller would
     * Use the provided certificate chain and possibly-encrypted private key as the server's
 * distributed under the License is distributed on an "AS IS" BASIS,
      this.rootCertificates = null;
 * Copyright 2020 The gRPC Authors
    privateKey = builder.privateKey;
      if (certificateChain == null && keyManagers == null) {

   * <p>This method may not be as simple as a set difference. There may be
  }
      try {
  /**
    }
     */
      }
     */
 * you may not use this file except in compliance with the License.
     * <p>If other manager sources are available (e.g., {@code getPrivateKey() != null}), then they
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
     * only the first instance implementing a particular interface is used. So generally there will
   * checking for specific types, like {@link javax.net.ssl.X509TrustManager}. Only a single entry
  public enum ClientAuth {
    return Arrays.copyOf(certificateChain, certificateChain.length);
     */
     * {@link #getRootCertificates()} (if {@code TrustManager} is available).
