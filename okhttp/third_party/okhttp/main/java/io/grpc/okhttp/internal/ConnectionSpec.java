

      } else {
      return false;
    return Util.immutableList(result);
   * An N*M intersection that terminates if any intersection is found. The sizes of both
  }
   *
          CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384,
      if (!tls) throw new IllegalStateException("no TLS extensions for cleartext connections");
          Arrays.asList(sslSocket.getSupportedCipherSuites()).contains(fallbackScsv);
 * distributed under the License is distributed on an "AS IS" BASIS,
          CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256,
  public static final ConnectionSpec COMPATIBLE_TLS = new Builder(MODERN_TLS)
      return this;
 */
    String[] cipherSuitesToEnable = null;
        this.cipherSuites = cipherSuites.clone();

  @Override public boolean equals(Object other) {
    }
    TlsVersion[] result = new TlsVersion[tlsVersions.length];
    }
   * match the socket's enabled cipher suites. If there are no required cipher suites the socket
          CipherSuite.TLS_AES_256_GCM_SHA384,


    public Builder tlsVersions(TlsVersion... tlsVersions) {
  public static final ConnectionSpec CLEARTEXT = new Builder(false).build();
    }
/*
import java.util.Arrays;

      final String fallbackScsv = "TLS_FALLBACK_SCSV";
  }
  }
    return true;
 */
    if (isFallback) {
    CipherSuite[] result = new CipherSuite[cipherSuites.length];
      // Convert enums to the string names Java wants. This makes a defensive copy!
   * arguments are assumed to be so small, and the likelihood of an intersection so great, that it
    }
    sslSocket.setEnabledProtocols(specToApply.tlsVersions);

    }
      this.tls = connectionSpec.tls;
   * is not worth the CPU cost of sorting or the memory cost of hashing.
    // null means "use default set".

      if (!Arrays.equals(this.cipherSuites, that.cipherSuites)) return false;
   * cipher suites enabled by default should be used.
 * Unless required by applicable law or agreed to in writing, software
  public static final ConnectionSpec MODERN_TLS = new Builder(true)
  }
      if (this.supportsTlsExtensions != that.supportsTlsExtensions) return false;

      }
      boolean socketSupportsFallbackScsv =
    }
   * socket's enabled protocols.
      }



          + ", tlsVersions=" + tlsVersions()
      .supportsTlsExtensions(true)
          CipherSuite.TLS_AES_128_GCM_SHA256,
 * you may not use this file except in compliance with the License.
        this.tlsVersions = null;



  };
          CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA,
    return false;
      .tlsVersions(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2)
  public boolean isTls() {
 * https:} URLs, this includes the TLS version and cipher suites to use when negotiating a secure
  /**
        strings[i] = tlsVersions[i].javaName;
        // This makes a defensive copy!


    if (cipherSuites != null) {
      return this;

          + ", supportsTlsExtensions=" + supportsTlsExtensions
  }
    } else {
   */
    int result = 17;
    ConnectionSpec specToApply = supportedSpec(sslSocket, isFallback);
    }
  /** Applies this spec to {@code sslSocket}. */
    for (int i = 0; i < cipherSuites.length; i++) {

      if (Util.equal(value, arrayValue)) {
 *
    public Builder tlsVersions(String... tlsVersions) {
      return false;
    if (tls) {
          // TLSv1.3.
  }

  @Override public String toString() {

  }
   * default set".

      } else {

      .build();
    }
    }
  /**
      // In accordance with https://tools.ietf.org/html/draft-ietf-tls-downgrade-scsv-00
        String[] oldEnabledCipherSuites = cipherSuitesToEnable != null
 * You may obtain a copy of the License at
        strings[i] = cipherSuites[i].javaName;
      this.tls = tls;
  private static final CipherSuite[] APPROVED_CIPHER_SUITES = new CipherSuite[] {
      this.supportsTlsExtensions = connectionSpec.supportsTlsExtensions;
    }
   * Returns a copy of this that omits cipher suites and TLS versions not enabled by
  /**
  }
  private ConnectionSpec(Builder builder) {
      sslSocket.setEnabledCipherSuites(cipherSuitesToEnable);
          CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA,
    public Builder cipherSuites(CipherSuite... cipherSuites) {

 * Forked from OkHttp 2.5.0
 */
    return supportsTlsExtensions;
  private final String[] cipherSuites;

    String[] enabledProtocols = socket.getEnabledProtocols();
    if (!tls) {
    this.supportsTlsExtensions = builder.supportsTlsExtensions;
      cipherSuitesToEnable =
          // TLSv1.0, TLSv1.1, TLSv1.2.
        return true;
            : sslSocket.getEnabledCipherSuites();
 * See the License for the specific language governing permissions and
 * Specifies configuration for the socket connection that HTTP traffic travels through. For {@code
  /** A backwards-compatible fallback connection for interop with obsolete servers. */
      requiredCiphersEnabled = nonEmptyIntersection(cipherSuites, enabledCipherSuites);
          CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA,
      // the SCSV cipher is added to signal that a protocol fallback has taken place.


          // Note that the following cipher suites are all on HTTP/2's bad cipher suites list. We'll
    if (a == null || b == null || a.length == 0 || b.length == 0) {
      String[] enabledCipherSuites = socket.getEnabledCipherSuites();
   * In order for a socket to be compatible the enabled cipher suites and protocols must intersect.
 *      http://www.apache.org/licenses/LICENSE-2.0
  // See https://tinyurl.com/okhttp-cipher-suites for availability.
    }
    return false;
import javax.net.ssl.SSLSocket;
    }
        .cipherSuites(cipherSuitesToEnable)
   * Used if tls == true. The cipher suites to set on the SSLSocket. {@code null} means "use

          Util.intersect(String.class, cipherSuites, cipherSuitesToSelectFrom);
          // continue to include them until better suites are commonly available.
   * Returns {@code true} if the socket, as currently configured, supports this ConnectionSpec.
  private static <T> boolean contains(T[] array, T value) {
      return this;
          CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256,

      String cipherSuitesString = cipherSuites == null ? "[use default]" : cipherSuites.toString();
      return new ConnectionSpec(this);
    }
    if (!(other instanceof ConnectionSpec)) return false;
      result = 31 * result + (supportsTlsExtensions ? 0 : 1);

  }
      .tlsVersions(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0)

          CipherSuite.TLS_RSA_WITH_AES_256_GCM_SHA384,
    public Builder(boolean tls) {
  final boolean supportsTlsExtensions;

  public static final class Builder {


      }
   */
    }
    }
   *
    if (cipherSuitesToEnable != null) {
  private final String[] tlsVersions;
          CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384,
      return this;
          CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256,
public final class ConnectionSpec {
 * limitations under the License.
  @Override public int hashCode() {
/*
  public boolean isCompatible(SSLSocket socket) {
  // This is nearly equal to the cipher suites supported in Chrome 72, current as of 2019-02-24.
   * {@code sslSocket}.
    }
    return new Builder(this)
    for (String toFind : a) {
    private String[] cipherSuites;
  }
      return null;
      if (!tls) throw new IllegalStateException("no cipher suites for cleartext connections");

      requiredCiphersEnabled = socket.getEnabledCipherSuites().length > 0;
    private boolean tls;
    this.tlsVersions = builder.tlsVersions;
  }
        cipherSuitesToEnable = newEnabledCipherSuites;
    }
      if (cipherSuites == null) {
    }
   * Returns the cipher suites to use for a connection. This method can return {@code null} if the
  /** A modern TLS connection with extensions like SNI and ALPN available. */
      String[] strings = new String[tlsVersions.length];
  /** Unencrypted, unauthenticated connections for {@code http:} URLs. */
    return result;

      this.supportsTlsExtensions = supportsTlsExtensions;
    }
    String[] protocolsToEnable = Util.intersect(String.class, tlsVersions, protocolsToSelectFrom);

    public Builder cipherSuites(String... cipherSuites) {
   * <p>For cipher suites, at least one of the {@link #cipherSuites() required cipher suites} must
      .cipherSuites(APPROVED_CIPHER_SUITES)
    private boolean supportsTlsExtensions;

   * <p>For protocols, at least one of the {@link #tlsVersions() required protocols} must match the
  }
      this.cipherSuites = connectionSpec.cipherSuites;
    this.tls = builder.tls;


        return true;
package io.grpc.okhttp.internal;
            ? cipherSuitesToEnable

      result[i] = TlsVersion.forJavaName(tlsVersions[i]);
          CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA
    public ConnectionSpec build() {
      .build();
  final boolean tls;
    if (!requiredProtocolsEnabled) {
      String[] strings = new String[cipherSuites.length];
      for (int i = 0; i < cipherSuites.length; i++) {
      }
        this.tlsVersions = tlsVersions.clone();
  }
   * must have at least one cipher suite enabled.
      if (!tls) throw new IllegalStateException("no cipher suites for cleartext connections");

      return "ConnectionSpec(cipherSuites=" + cipherSuitesString
  public List<TlsVersion> tlsVersions() {
    public Builder supportsTlsExtensions(boolean supportsTlsExtensions) {
  public List<CipherSuite> cipherSuites() {
      for (int i = 0; i < tlsVersions.length; i++) {
  private static boolean nonEmptyIntersection(String[] a, String[] b) {
        throw new IllegalArgumentException("At least one TlsVersion is required");
 * connection.
          CipherSuite.TLS_CHACHA20_POLY1305_SHA256,

    public Builder(ConnectionSpec connectionSpec) {
    return Util.immutableList(result);
    }
      if (tlsVersions == null) {

      String[] cipherSuitesToSelectFrom = sslSocket.getEnabledCipherSuites();
        // Add the SCSV cipher to the set of enabled cipher suites iff it is supported.

      return "ConnectionSpec()";
    }
      }
      this.tlsVersions = connectionSpec.tlsVersions;
    String[] protocolsToSelectFrom = sslSocket.getEnabledProtocols();

      if (contains(b, toFind)) {
    if (other == this) return true;
      }
      .supportsTlsExtensions(true)
    } else {
        .tlsVersions(protocolsToEnable)

    boolean requiredProtocolsEnabled = nonEmptyIntersection(tlsVersions, enabledProtocols);
/**

      result = 31 * result + Arrays.hashCode(cipherSuites);
          CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256,
   */
      this.cipherSuites = strings;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA,
        // This makes a defensive copy!
      // Convert enums to the string names Java wants. This makes a defensive copy!
      if (socketSupportsFallbackScsv) {
    if (tls) {
    private String[] tlsVersions;
 *
    if (this.tls != that.tls) return false;
    return tls;
    String[] cipherSuitesToEnable = specToApply.cipherSuites;
    return requiredCiphersEnabled;
      result[i] = CipherSuite.forJavaName(cipherSuites[i]);
   */
    boolean requiredCiphersEnabled;
      List<CipherSuite> cipherSuites = cipherSuites();
 * Licensed under the Apache License, Version 2.0 (the "License");
          + ")";
import java.util.List;
    }

    if (tls) {
        System.arraycopy(oldEnabledCipherSuites, 0,
        .build();

  public void apply(SSLSocket sslSocket, boolean isFallback) {
  /** Used if tls == true. The TLS protocol versions to use. */
   */
      if (!tls) throw new IllegalStateException("no TLS versions for cleartext connections");
      }
        newEnabledCipherSuites[newEnabledCipherSuites.length - 1] = fallbackScsv;
  }
      if (!tls) throw new IllegalStateException("no TLS versions for cleartext connections");
 * Copyright (C) 2014 Square, Inc.
      return false;
  /**
      result = 31 * result + Arrays.hashCode(tlsVersions);
    if (cipherSuites == null) {
  /**
      this.tlsVersions = strings;
    if (cipherSuites == null) {
        String[] newEnabledCipherSuites = new String[oldEnabledCipherSuites.length + 1];
      }
      if (tlsVersions.length == 0) {
            newEnabledCipherSuites, 0, oldEnabledCipherSuites.length);
  public boolean supportsTlsExtensions() {
      if (!Arrays.equals(this.tlsVersions, that.tlsVersions)) return false;
          CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256,
    for (int i = 0; i < tlsVersions.length; i++) {
}
    }
    for (T arrayValue : array) {
        this.cipherSuites = null;

    this.cipherSuites = builder.cipherSuites;
      return this;
  private ConnectionSpec supportedSpec(SSLSocket sslSocket, boolean isFallback) {
    ConnectionSpec that = (ConnectionSpec) other;
 *
