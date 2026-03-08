
import java.io.FileInputStream;
     */
    MTLS,
      this.keyManagers = null;
     * those alternative representations if it prefers. But before doing so it <em>must</em> first
      return null;
    private List<KeyManager> keyManagers;

  /** Builder for {@link TlsChannelCredentials}. */
 * Copyright 2020 The gRPC Authors
     * should be PEM-encoded and the key is an unencrypted PKCS#8 key (file headers have "BEGIN
    rootCertificates = builder.rootCertificates;
    /**
        InputStream privateKeyIs = new FileInputStream(privateKey);

  }
      } finally {
   * for specific types, like {@link javax.net.ssl.X509KeyManager}. Only a single entry for a type
     */
    return keyManagers;
     * Requires {@link Feature#FAKE} to be understood. For use in testing consumers of this
  public ChannelCredentials withoutBearerTokens() {
     * #getTrustManagers()}. Generally {@link #MTLS} should also be supported, as that is the more
     * just be a single entry and it implements {@link javax.net.ssl.X509KeyManager}.
   * @param understoodFeatures the features understood by the caller
     * may be alternative representations of the same configuration and the consumer is free to use
import java.util.EnumSet;
      return this;
  public static ChannelCredentials create() {
  private final byte[] rootCertificates;
     * credential.
  public byte[] getPrivateKey() {
   */
   * for a type is used. Entries earlier in the list are higher priority. If {@code null}, trust
    /** Construct the credentials. */
   * Root trust certificates for verifying the server's identity that override the system's
      try {
 * Unless required by applicable law or agreed to in writing, software
          return keyManager(certChainIs, privateKeyIs, privateKeyPassword);

     * observing {@link #getCertificateChain}, {@link #getPrivateKey}, and {@link
    private byte[] certificateChain;
   */
        throws IOException {
    private void clearKeyManagers() {
     * Use the provided root certificates to verify the server's identity instead of the system's
    public Builder trustManager(File rootCerts) throws IOException {
     */
    if (privateKey == null) {
  private static void requiredFeature(
    /**
    certificateChain = builder.certificateChain;
  }
     * responsible for key or trust material and usage; there is no need to check other manager

 * distributed under the License is distributed on an "AS IS" BASIS,
      return this;
   */
public final class TlsChannelCredentials extends ChannelCredentials {
    }
 * must verify they understand the configuration via the {@link #incomprehensible
import java.util.Arrays;
import java.util.Collections;
          Arrays.asList(keyManagers)));
      clearTrustManagers();
    ;
  TlsChannelCredentials(Builder builder) {

     */
     * key is unencrypted, then password must be {@code null}.
    }

     * (file header has "BEGIN CERTIFICATE", and would occur once per certificate).
import javax.net.ssl.TrustManager;
    if (rootCertificates == null) {
     */
  }
     * <p>If other manager sources are available (e.g., {@code getPrivateKey() != null}), then they
      this.rootCertificates = null;
  }
      incomprehensible.add(feature);

   * need to look at the configuration to determine if only the supported

  }
  public String getPrivateKeyPassword() {
     * Use the provided certificate chain and private key as the client's identity. Generally they
   */
   * the features listed, otherwise returns a hint of features that are lacking
      this.keyManagers = keyManagerList;
    /**
      this.trustManagers = null;
      clearKeyManagers();
    }
   *
   * handle the feature. It simply means the caller understands the feature
  private final byte[] privateKey;
import java.util.ArrayList;
    trustManagers = builder.trustManagers;
    return Collections.unmodifiableSet(incomprehensible);

   * @return empty set if the caller can adequately understand the configuration
  private final List<KeyManager> keyManagers;


    }
     */
   * <p>An "understood" feature does not imply the caller is able to fully
  private final List<TrustManager> trustManagers;
        try {
  public static final class Builder {
     * Use the provided certificate chain and possibly-encrypted private key as the client's
 * Licensed under the Apache License, Version 2.0 (the "License");
     * a call to {@link #incomprehensible incomprehensible()} is implemented properly.
package io.grpc;
    public Builder keyManager(KeyManager... keyManagers) {
  /** Returns the password to decrypt the private key, or {@code null} if unencrypted. */
    public Builder requireFakeFeature() {
   *
   * information is provided via a different method or no client identity is available.

  }
 * use customary default root certificates.
      byte[] privateKeyBytes = ByteStreams.toByteArray(privateKey);
     */
    return privateKeyPassword;

    private byte[] privateKey;
   *
    }
  @Override
 */
      this.trustManagers = trustManagerList;
    if (rootCertificates != null || privateKey != null || keyManagers != null) {
 *
    if (certificateChain == null) {
      return keyManager(certChain, privateKey, null);
     */
   * multiple features that can independently satisfy a piece of configuration.
      requiredFeature(understoodFeatures, incomprehensible, Feature.FAKE);
      byte[] rootCertsBytes = ByteStreams.toByteArray(rootCerts);
      InputStream rootCertsIs = new FileInputStream(rootCerts);
      return new TlsChannelCredentials(this);
     * Although multiple are allowed, only the first instance implementing a particular interface is
  /** Use TLS with its defaults. */
   * The private key for the client's identity, as a new byte array. Generally should be in PKCS#8
     * javax.net.ssl.X509TrustManager}.
     * KeyManager} is available), or {@link #getRootCertificates()} (if {@code TrustManager} is
  public byte[] getCertificateChain() {
    public Builder keyManager(File certChain, File privateKey, String privateKeyPassword)
    /**
    private void clearTrustManagers() {

    public Builder keyManager(File certChain, File privateKey) throws IOException {
      List<TrustManager> trustManagerList = Collections.unmodifiableList(new ArrayList<>(
   * may support just a subset of a feature, in which case the caller would
 * incomprehensible()} method. Unless overridden by a {@code Feature}, server verification should
    /**
    private Builder() {}
        return trustManager(rootCertsIs);
    }
/**
  /**
     */
      requiredFeature(understoodFeatures, incomprehensible, Feature.MTLS);
 */
   * <p>This method may not be as simple as a set difference. There may be
 * you may not use this file except in compliance with the License.
      return this;

     * default. Generally they should be PEM-encoded with all the certificates concatenated together
 * You may obtain a copy of the License at
   * manager information is provided via the system's default or a different method.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * should be PEM-encoded and the key is an unencrypted PKCS#8 key (file headers have "BEGIN
   * password will be {@code null}. If {@code null}, some feature is providing key manager
   * <p>An empty set does not imply that the credentials are fully understood.
      this.certificateChain = null;
}
      this.privateKey = null;
    }
    return Arrays.copyOf(privateKey, privateKey.length);
  }

import java.util.List;
      clearTrustManagers();
     */
      try {
    return new Builder();
     * TrustManager} objects. This feature requires observing {@link #getKeyManagers()} and {@link
    /**
     * CERTIFICATE" and "BEGIN PRIVATE KEY").
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
   * PEM-encoded. If {@code null}, some feature is providing key manager information via a different
      byte[] certChainBytes = ByteStreams.toByteArray(certChain);
  public Set<Feature> incomprehensible(Set<Feature> understoodFeatures) {
   * format. If encrypted, {@link #getPrivateKeyPassword} is the decryption key. If unencrypted, the
     * (file header has "BEGIN CERTIFICATE", and would occur once per certificate).
        certChainIs.close();
     * Key managers and trust managers may be specified as {@link KeyManager} and {@link

   * should generally be an {@link java.util.EnumSet}. {@code
      requiredFeature(understoodFeatures, incomprehensible, Feature.CUSTOM_MANAGERS);
     * certificates.
   * Features to understand TLS configuration. Additional enum values may be added in the future.
import java.io.InputStream;
   * enough to use the appropriate APIs to read the configuration. The caller
     * check that it understands that alternative representation by using {@link #incomprehensible}
   * <p>Since {@code Feature} is an {@code enum}, {@code understoodFeatures}
      this.rootCertificates = rootCertsBytes;
 *
    keyManagers = builder.keyManagers;

  public List<KeyManager> getKeyManagers() {
    }
  private final boolean fakeFeature;
  public static Builder newBuilder() {
    public Builder keyManager(InputStream certChain, InputStream privateKey) throws IOException {
  /**
        rootCertsIs.close();
   * understoodFeatures} will not be modified.
    if (fakeFeature) {

      List<KeyManager> keyManagerList = Collections.unmodifiableList(new ArrayList<>(
   */
   * information via a different method or no client identity is available.
   * is used. Entries earlier in the list are higher priority. If {@code null}, key manager
    private boolean fakeFeature;
    private List<TrustManager> trustManagers;
      fakeFeature = true;
    public Builder trustManager(InputStream rootCerts) throws IOException {
      Set<Feature> understoodFeatures, Set<Feature> incomprehensible, Feature feature) {
    }

      }
      return null;
    }
     * <em>without</em> the {@code CUSTOM_MANAGERS} feature.
   *
    }
   *
     * common method of configuration. When a manager is non-{@code null}, then it is wholly

      return this;
     * default. Generally they should be PEM-encoded with all the certificates concatenated together
     */
  public enum Feature {
    return newBuilder().build();
     * Use the provided certificate chain and private key as the client's identity. Generally they
      this.privateKey = privateKeyBytes;

    private String privateKeyPassword;
   * method or no client identity is available.
   * The certificate chain for the client's identity, as a new byte array. Generally should be
   * defaults. Generally PEM-encoded with multiple certificates concatenated.
     * sources like {@link #getCertificateChain()} or {@link #getPrivateKey()} (if {@code
import java.io.File;
      return keyManager(certChain, privateKey, null);
      } finally {
    }
     * key is unencrypted, then password must be {@code null}.
    public Builder keyManager(
    privateKeyPassword = builder.privateKeyPassword;
   */
    if (!understoodFeatures.contains(feature)) {
   * subset is used.
    }

     * identity. Generally they should be PEM-encoded and the key is a PKCS#8 key. If the private
   * checking for specific types, like {@link javax.net.ssl.X509TrustManager}. Only a single entry
    public ChannelCredentials build() {
        } finally {
/*
     * root certificates are provided the trust manager will default to the system's root
   * returned, even though only one may be necessary.
  private final String privateKeyPassword;
  /** Creates a builder for changing default configuration. */
   * Returns the key manager list which provides the client's identity. Entries are scanned checking

    /**
  }
 * limitations under the License.

import java.util.Set;
     * certificates are used to configure a trust manager for verifying the server's identity. If no
        throws IOException {
    return this;
      this.privateKeyPassword = privateKeyPassword;
    }
import javax.net.ssl.KeyManager;
     * A feature that no consumer should understand. It should be used for unit testing to confirm
      return this;
     * identity. Generally they should be PEM-encoded and the key is a PKCS#8 key. If the private
    /**
   * to understand the configuration to be used for manual debugging.
     * available).
    if (keyManagers != null || trustManagers != null) {
     */
  public byte[] getRootCertificates() {

      }
     * private key are used to configure a key manager to provide the client's identity. If no
    }
     * Use the provided root certificates to verify the server's identity instead of the system's
     * CERTIFICATE" and "BEGIN PRIVATE KEY").
  /**
    }
      return null;
import com.google.common.io.ByteStreams;
          Arrays.asList(trustManagers)));
 * TLS credentials, providing server authentication and encryption. Consumers of this credential
    CUSTOM_MANAGERS,
      this.certificateChain = certChainBytes;
     * #getPrivateKeyPassword} as well as {@link #getRootCertificates()}. The certificate chain and
    }
  public List<TrustManager> getTrustManagers() {
    /**
  }
        InputStream certChain, InputStream privateKey, String privateKeyPassword)
  /**
  /**
          privateKeyIs.close();
    fakeFeature = builder.fakeFeature;
  private final byte[] certificateChain;
        }
   */
     * Use the provided certificate chain and possibly-encrypted private key as the client's
     * only the first instance implementing a particular interface is used. So generally there will

    return trustManagers;

    private byte[] rootCertificates;
      clearKeyManagers();
    /**
     * Client identity may be provided and server verification can be tuned. This feature requires
     * Have the provided trust manager verify the server's identity instead of the system's default.
    /**
  /**
     * certificate chain and private key are provided the client will have no identity. The root
  }
    privateKey = builder.privateKey;
    public Builder trustManager(TrustManager... trustManagers) {
    return Arrays.copyOf(rootCertificates, rootCertificates.length);
    return Arrays.copyOf(certificateChain, certificateChain.length);
  /**
  }
    }
  }
     * Have the provided key manager select the client's identity. Although multiple are allowed,
     *
     * used. So generally there will just be a single entry and it implements {@link
    Set<Feature> incomprehensible = EnumSet.noneOf(Feature.class);
    /**
   * If the configuration is incomprehensible, all such features would be
   * Returns the trust manager list which verifies the server's identity. Entries are scanned
      this.privateKeyPassword = null;
import java.io.IOException;
   * Returns an empty set if this credential can be adequately understood via
   * There may be optional configuration that can be ignored if not understood.

  }
 * See the License for the specific language governing permissions and
 *
    FAKE,
      InputStream certChainIs = new FileInputStream(certChain);
  }
