 *
      sslEngine.setSSLParameters(sslParams);
    SSLParameters sslParams = sslEngine.getSSLParameters();
  private static boolean verifyDnsNameInSanList(
    verifySubjectAltNameInChain(chain, certContext != null
        && !splitPattern[1].contains("*")
    if (spiffeTrustMapDelegates != null) {
    // verify SANs only in the top cert (leaf cert)
          }
    if (names == null || names.isEmpty()) {
  XdsX509TrustManager(@Nullable CertificateValidationContext certContext,
    List<StringMatcher> sniMatchers = null;
import java.security.cert.CertificateParsingException;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return false;
    if (socket instanceof SSLSocket) {
      }
      String altNameFromCert, StringMatcher sanToVerifyMatcher) {

      case PREFIX:
      case ALT_URI_NAME:
  private static boolean verifyDnsNameContains(
          String altNameFromCert, RegexMatcher sanToVerifySafeRegex) {
          if (serverName instanceof SNIHostName) {
  private static boolean verifyDnsNameExact(
    }
    return delegate.getAcceptedIssuers();
  }
import java.util.ArrayList;
      throws CertificateException {
import java.util.Map;
          && labelWildcardMatch(splitDnsName[0], splitPattern[0]);
    }
 */
      return false;
        ? certContext.getMatchSubjectAltNamesList() : new ArrayList<>());
  @Override
      for (X509ExtendedTrustManager tm: spiffeTrustMapDelegates.values()) {
  private static final int ALT_DNS_NAME = 2;
    verifySubjectAltNameInChain(chain, sniMatchers);
    verifySubjectAltNameInChain(chain, sniMatchers);
    // at this point there's no match
      sniMatchers = getAutoSniSanMatchers(sslParams);
  private static final int ALT_IPA_NAME = 7;
            ? altNameFromCert.toLowerCase(Locale.ROOT).contains(
    return ignoreCase
import io.grpc.internal.SpiffeUtil;
import javax.net.ssl.SSLSocket;

      String altNameFromCert, String sanToVerifyPrefix, boolean ignoreCase) {
        throw new IllegalArgumentException(
      }
 *
      List<SNIServerName> serverNames = sslParams.getServerNames();
import com.google.common.annotations.VisibleForTesting;
      return false;
  @SuppressWarnings("deprecation") // gRFC A29 predates match_typed_subject_alt_names
  @Override


  // sun.security.x509.GeneralNameInterface
            sanToVerifyPrefix.toLowerCase(Locale.ROOT))
      SSLParameters sslParams = sslSocket.getSSLParameters();

    }
    verifySubjectAltNameInChain(chain, certContext != null
      case EXACT:
      throws CertificateException {
        }
import javax.net.ssl.X509ExtendedTrustManager;
  }
      boolean autoSniSanValidation) {
    Integer altNameType = (Integer) entry.get(0);
    if (sniMatchers.isEmpty() && certContext != null) {
import java.security.cert.X509Certificate;
  }
    if (peerCertChain == null || peerCertChain.length < 1) {

      throws CertificateException {
import io.envoyproxy.envoy.type.matcher.v3.RegexMatcher;
      return false;
import java.util.Locale;
import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
      throw new CertificateException("Peer certificate(s) missing");
 * Copyright 2019 The gRPC Authors
    }
        ? sanToVerify.toLowerCase(Locale.ROOT) : sanToVerify);
        ? altNameFromCert.toLowerCase(Locale.ROOT) : altNameFromCert);

   */
  @Override
    if (verifyList.isEmpty()) {
        : sanToVerifyExact.equals(altNameFromCert);
 * SANs (subject-alternate-names) against the list in CertificateValidationContext.
      return splitDnsName[1].equals(splitPattern[1])
    if (sslParams != null) {
      if (!spiffeId.isPresent()) {
    if (Strings.isNullOrEmpty(sanToVerifyPrefix)) {
    return false;
      sniMatchers = sniMatchersTmp;
    chooseDelegate(chain).checkServerTrusted(chain, authType, socket);
      }

  @Override

    this.certContext = certContext;
  }
  }
    String[] splitDnsName = splitAtFirstDelimiter(ignoreCase
            altNameFromCert, sanToVerifyMatcher.getExact(), sanToVerifyMatcher.getIgnoreCase());
  @SuppressWarnings("deprecation") // gRFC A29 predates match_typed_subject_alt_names
import java.util.Arrays;
    }
        throw new CertificateException("Failed to extract SPIFFE ID from peer leaf certificate");
      }

  }
      return null;
          && dnsLabel.endsWith(pattern.substring(globIndex + 1));
      return false;
            altNameFromCert, sanToVerifyMatcher.getContains(), sanToVerifyMatcher.getIgnoreCase());
      List<StringMatcher> verifyList) throws CertificateException {
    // from OkHostnameVerifier.getSubjectAltNames
    }
        && !splitPattern[0].startsWith("xn--")) {
   * This is called from various check*Trusted methods.
  private static boolean verifyDnsNameSuffix(
 *     http://www.apache.org/licenses/LICENSE-2.0
        ? certContext.getMatchSubjectAltNamesList() : new ArrayList<>());
        return verifyDnsNameExact(
import com.google.common.collect.ImmutableMap;
      return false;
/**
    }
  }
 */
        throw new CertificateException(String.format("Spiffe Trust Map doesn't contain trust"
import javax.net.ssl.SSLParameters;
      throws CertificateException {
    if (pattern.equals("*")) {
import java.util.Set;


  // logic from Envoy::Extensions::TransportSockets::Tls::ContextImpl::verifySubjectAltName
      sniMatchers = getAutoSniSanMatchers(sslParams);
            ? altNameFromCert.toLowerCase(Locale.ROOT).endsWith(
      throws CertificateException {
  public void checkClientTrusted(X509Certificate[] chain, String authType, Socket socket)
import javax.net.ssl.X509TrustManager;
  private final X509ExtendedTrustManager delegate;
  @Override
      return spiffeTrustMapDelegates.get(trustDomain);
  private static boolean labelWildcardMatch(String dnsLabel, String pattern) {
            : altNameFromCert.endsWith(sanToVerifySuffix);

  public void checkServerTrusted(X509Certificate[] chain, String authType, Socket socket)

    verifySubjectAltNameInLeaf(peerCertChain[0], verifyList);
        ? sanToVerifyExact.equalsIgnoreCase(altNameFromCert)

  @Override
    String[] splitPattern = splitAtFirstDelimiter(ignoreCase
      return false;

    if (Strings.isNullOrEmpty(altNameFromCert)) {
  private final boolean autoSniSanValidation;
      default:
   * Verifies SANs in the peer cert chain against verify_subject_alt_name in the certContext.

  }
    return sniNamesToMatch;
      if (verifyDnsNameInPattern(altNameFromCert, verifySan)) {
import com.google.common.base.Optional;
  private static boolean verifyDnsNamePrefix(
import java.security.cert.CertificateException;

        return verifyDnsNamePrefix(
  @SuppressWarnings("deprecation") // gRFC A29 predates match_typed_subject_alt_names

      }
        for (SNIServerName serverName : serverNames) {
        ? certContext.getMatchSubjectAltNamesList() : new ArrayList<>());
    }
    if (spiffeTrustMapDelegates != null) {

      if (!spiffeTrustMapDelegates.containsKey(trustDomain)) {
      @SuppressWarnings("deprecation") // gRFC A29 predates match_typed_subject_alt_names
      throw new CertificateException("Peer certificate SAN check failed");
    this.delegate = null;
 * Unless required by applicable law or agreed to in writing, software
  }
  /**
      return !dnsLabel.isEmpty();
      String altNameFromCert, List<StringMatcher> verifySanList) {
    chooseDelegate(chain).checkClientTrusted(chain, authType, sslEngine);
    this.autoSniSanValidation = autoSniSanValidation;
    }
      }
  }
          && dnsLabel.startsWith(pattern.substring(0, globIndex))
      default:
  public void checkServerTrusted(X509Certificate[] chain, String authType, SSLEngine sslEngine)
      Map<String, X509ExtendedTrustManager> spiffeTrustMapDelegates,
    }
import java.net.Socket;
  private final Map<String, X509ExtendedTrustManager> spiffeTrustMapDelegates;
      return false;
import static com.google.common.base.Preconditions.checkNotNull;
 *
    if (splitPattern == null || splitDnsName == null) {

        ? certContext.getMatchSubjectAltNamesList() : new ArrayList<>());
        return true;
        return verifyDnsNameSuffix(
import java.util.HashSet;
            altNameFromCert, sanToVerifyMatcher.getSuffix(), sanToVerifyMatcher.getIgnoreCase());
    this.spiffeTrustMapDelegates = null;
      X509Certificate cert, List<StringMatcher> verifyList) throws CertificateException {
    }
 * See the License for the specific language governing permissions and
    }
  public void checkClientTrusted(X509Certificate[] chain, String authType, SSLEngine sslEngine)

 * Licensed under the Apache License, Version 2.0 (the "License");
            SNIHostName sniHostName = (SNIHostName) serverName;
        return verifyDnsNameContains(
    chooseDelegate(chain).checkServerTrusted(chain, authType);
    Pattern safeRegExMatch = Pattern.compile(sanToVerifySafeRegex.getRegex());
    if (Strings.isNullOrEmpty(sanToVerifySubstring)) {
    switch (altNameType) {
      throws CertificateException {

  }
      String trustDomain = spiffeId.get().getTrustDomain();
    // Check the special case of a single * pattern, as it's common.
      String altNameFromCert, String sanToVerifyExact, boolean ignoreCase) {
  private static boolean verifyDnsNameInPattern(
    List<StringMatcher> sniNamesToMatch = new ArrayList<>();
            String hostName = sniHostName.getAsciiName();
          String altNameFromCert, String sanToVerifySubstring, boolean ignoreCase) {
  }
    }
      if (serverNames != null) {

      case ALT_DNS_NAME:
  private X509ExtendedTrustManager chooseDelegate(X509Certificate[] chain)
        return false;

            + " domain '%s' from peer leaf certificate", trustDomain));
import com.google.common.base.Strings;
    List<StringMatcher> sniMatchers = null;
    }
      return;
    verifySubjectAltNameInChain(chain, certContext != null
    }
    switch (sanToVerifyMatcher.getMatchPatternCase()) {
 * limitations under the License.
  @Override
  private static void verifySubjectAltNameInLeaf(
    int globIndex = pattern.indexOf(glob);

      return;
  }
final class XdsX509TrustManager extends X509ExtendedTrustManager implements X509TrustManager {
    if (splitDnsName[0].startsWith("xn--")) {
        return;
    }
    this.certContext = certContext;
    verifySubjectAltNameInChain(chain, certContext != null
    int index = s.indexOf('.');
      return dnsLabel.length() >= pattern.length() - 1
import com.google.re2j.Pattern;
    return false;
  }
    Collection<List<?>> names = cert.getSubjectAlternativeNames();
 * distributed under the License is distributed on an "AS IS" BASIS,
    }

    }
    }
                sanToVerifySuffix.toLowerCase(Locale.ROOT))
        return verifyDnsNameSafeRegex(altNameFromCert, sanToVerifyMatcher.getSafeRegex());
  }
    }
import javax.net.ssl.SSLEngine;
      throw new CertificateParsingException("Invalid SAN entry");
    }
        return verifyDnsNameInSanList((String) entry.get(1), verifySanList);
    chooseDelegate(chain).checkServerTrusted(chain, authType, sslEngine);
  XdsX509TrustManager(@Nullable CertificateValidationContext certContext,
      throws CertificateException {
    for (List<?> name : names) {
    }
      Optional<SpiffeUtil.SpiffeId> spiffeId = SpiffeUtil.extractSpiffeId(chain);
    }
    if (Strings.isNullOrEmpty(sanToVerifyExact)) {

    }
      SSLSocket sslSocket = (SSLSocket) socket;
    if (sanToVerifyExact.contains("*")) {
    if (altNameType == null) {
        : altNameFromCert.startsWith(sanToVerifyPrefix);

    }
    if (entry == null || entry.size() < 2) {
/*
    return ignoreCase
  public void checkServerTrusted(X509Certificate[] chain, String authType)
  private List<StringMatcher> getAutoSniSanMatchers(SSLParameters sslParams) {
  }
      return verifyDnsNameWildcard(altNameFromCert, sanToVerifyExact, ignoreCase);
      if (verifyOneSanInList(name, verifyList)) {
    throw new CertificateException("Peer certificate SAN check failed");
  // ref: io.grpc.okhttp.internal.OkHostnameVerifier and
import java.util.List;
    if (pattern.indexOf(glob, globIndex + 1) == -1) {
      case SUFFIX:
import javax.annotation.Nullable;
        sslSocket.setSSLParameters(sslParams);
      sniMatchers = sniMatchersTmp;
  }
        sslParams.setEndpointIdentificationAlgorithm("");
  }
    if (sniMatchers.isEmpty() && certContext != null) {
  void verifySubjectAltNameInChain(X509Certificate[] peerCertChain,
 * You may obtain a copy of the License at
import javax.net.ssl.SNIServerName;
      throw new CertificateParsingException("Invalid SAN entry: null altNameType");
    if (certContext == null) {
  }
    this.autoSniSanValidation = autoSniSanValidation;
      @SuppressWarnings("deprecation") // gRFC A29 predates match_typed_subject_alt_names
  @SuppressWarnings("deprecation") // gRFC A29 predates match_typed_subject_alt_names
import java.util.Collection;
    if (autoSniSanValidation) {
    if (Strings.isNullOrEmpty(sanToVerifySuffix)) {
      sslParams.setEndpointIdentificationAlgorithm("");
    this.delegate = delegate;
    chooseDelegate(chain).checkClientTrusted(chain, authType);
      }
    checkNotNull(delegate, "delegate");
    }
      throws CertificateParsingException {
            sniNamesToMatch.add(StringMatcher.newBuilder().setExact(hostName).build());
        ? altNameFromCert.toLowerCase(Locale.ROOT).startsWith(
      List<StringMatcher> sniMatchersTmp = certContext.getMatchSubjectAltNamesList();
    return new String[]{s.substring(0, index), s.substring(index + 1)};
  private static boolean verifyDnsNameWildcard(
  }
    this.spiffeTrustMapDelegates = ImmutableMap.copyOf(spiffeTrustMapDelegates);
      case ALT_IPA_NAME:
    }
  private final CertificateValidationContext certContext;
 * you may not use this file except in compliance with the License.
      if (sslParams != null) {
  }
    final char glob = '*';
                sanToVerifySubstring.toLowerCase(Locale.ROOT))
    if (index == -1) {
    return ignoreCase
 * Extension of {@link X509ExtendedTrustManager} that implements verification of
  public void checkClientTrusted(X509Certificate[] chain, String authType)
  @VisibleForTesting
  private static boolean verifyOneSanInList(List<?> entry, List<StringMatcher> verifySanList)
  }
    } else {
            "Unknown match-pattern-case " + sanToVerifyMatcher.getMatchPatternCase());
  }
    return ignoreCase
      Set<X509Certificate> result = new HashSet<>();
      case CONTAINS:
    for (StringMatcher verifySan : verifySanList) {
            altNameFromCert, sanToVerifyMatcher.getPrefix(), sanToVerifyMatcher.getIgnoreCase());
    chooseDelegate(chain).checkClientTrusted(chain, authType, socket);
    checkNotNull(spiffeTrustMapDelegates, "spiffeTrustMapDelegates");
      case SAFE_REGEX:
import io.envoyproxy.envoy.type.matcher.v3.StringMatcher;
      return result.toArray(new X509Certificate[0]);
    }
      String altNameFromCert, String sanToVerify, boolean ignoreCase) {
            : altNameFromCert.contains(sanToVerifySubstring);
      return delegate;

    return safeRegExMatch.matches(altNameFromCert);
  private static final int ALT_URI_NAME = 6;
  private static boolean verifyDnsNameSafeRegex(
                      X509ExtendedTrustManager delegate,
}
          String altNameFromCert, String sanToVerifySuffix, boolean ignoreCase) {
    if (splitPattern[0].contains("*")
package io.grpc.xds.internal.security.trust;
  public X509Certificate[] getAcceptedIssuers() {
                      boolean autoSniSanValidation) {
        result.addAll(Arrays.asList(tm.getAcceptedIssuers()));
      List<StringMatcher> sniMatchersTmp = certContext.getMatchSubjectAltNamesList();
  private static String[] splitAtFirstDelimiter(String s) {
import javax.net.ssl.SNIHostName;
    }
  }
  @Nullable
