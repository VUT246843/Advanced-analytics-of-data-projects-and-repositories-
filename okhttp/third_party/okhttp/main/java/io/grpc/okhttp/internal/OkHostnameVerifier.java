    // presented to this method should also be treated as absolute for the purposes of matching
    //    a*b.example.com, a.*.example.com are not permitted.

      return false;
   * @param input the string to check.
      if (cn != null) {
  }

    try {
  /**
  /**
      // RFC 2818 advises using the most specific name for matching.
  }
import javax.security.auth.x500.X500Principal;
      // hostName too short to match the pattern.

  private static final int ALT_DNS_NAME = 2;
        || pattern.endsWith("..")) {
    if (!pattern.contains("*")) {
 *
    return false;
   * Quick and dirty pattern to differentiate IP addresses from hostnames. This
import java.util.Collections;
  }
    // hostName must end with the region of pattern following the asterisk.
import com.google.common.base.Utf8;
import java.util.Locale;
   */
}
    //    For example, *.example.com is permitted, while *a.example.com, a*.example.com,
  static boolean verifyAsIpAddress(String host) {
   */
    pattern = Ascii.toLowerCase(pattern);
      hasDns = true;
package io.grpc.okhttp.internal;
    for (int i = 0, size = altNames.size(); i < size; i++) {
    // 2. Asterisk (*) cannot match across domain name labels.
      // Not a wildcard pattern -- hostName and pattern must match exactly.
    }

    List<String> result = new ArrayList<>();
  private static final int ALT_IPA_NAME = 7;
  @SuppressWarnings("MixedMutabilityReturnType")
import java.nio.charset.StandardCharsets;
  private boolean verify(String host, X509Certificate certificate) {
   *

 * href="http://www.ietf.org/rfc/rfc2818.txt">RFC 2818</a>.
    }
 *  limitations under the License.
      }
      }
    //    For example, *.example.com matches test.example.com but does not match
  }
    result.addAll(altIpaNames);
        return Collections.emptyList();
import java.util.List;
  }
  private OkHostnameVerifier() {
      return false;
import javax.net.ssl.SSLSession;
      }
    // Wildcard pattern
    // 1. Asterisk (*) is only permitted in the left-most domain name label and must be the
  /**
    }
import javax.net.ssl.SSLException;
import java.util.regex.Pattern;
    // Only ASCII characters are 1 byte in UTF-8.
    hostName = Ascii.toLowerCase(hostName);
          continue;
      String cn = new DistinguishedNameParser(principal).findMostSpecific("cn");
  /**
      // Invalid pattern/domain name
    }
   * Returns true if {@code certificate} matches {@code hostName}.
  private boolean verifyHostName(String hostName, X509Certificate certificate) {
    } catch (SSLException e) {
      return false;
 *  See the License for the specific language governing permissions and
  public static List<String> allSubjectAltNames(X509Certificate certificate) {
   * <p>This matches IPv6 addresses as a hex string containing at least one
    if (hostName == null || hostName.length() == 0 || hostName.startsWith(".")
   * @param pattern domain name pattern from certificate. May be a wildcard pattern such as
    String suffix = pattern.substring(1);
    // Optimization: check whether hostName is too short to match the pattern. hostName must be at
/**
   * Returns true if {@code certificate} matches {@code ipAddress}.
  }

    }
    List<String> altDnsNames = getSubjectAltNames(certificate, ALT_DNS_NAME);
      // Asterisk is matching across domain name labels -- not permitted.
    //   www.android.com  matches www.android.com.
 *  the License.  You may obtain a copy of the License at
  private boolean verifyIpAddress(String ipAddress, X509Certificate certificate) {
      if (subjectAltNames == null) {
   * colon, and possibly including dots after the first colon. It matches IPv4
      return false;
    }
      if (verifyHostName(hostName, altNames.get(i))) {
      return false;
   *
        }
    }
   * Returns true if {@code input} is an ASCII string.
        return true;
    if (!hostName.endsWith(".")) {
    if (suffixStartIndexInHostName > 0
    }
    //   www.android.com  matches www.android.com

   * Returns {@code true} iff {@code hostName} matches the domain name {@code pattern}.
  private static List<String> getSubjectAltNames(X509Certificate certificate, int type) {
      return false;
import java.util.Collection;
  }
 */
        && hostName.lastIndexOf('.', suffixStartIndexInHostName - 1) != -1) {

  private static boolean isAscii(String input) {
import java.util.ArrayList;
      "([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        }

    // hostName matches pattern
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return Utf8.encodedLength(input) == input.length();
    if (pattern == null || pattern.length() == 0 || pattern.startsWith(".")
 * A HostnameVerifier consistent with <a

  /**
  }

    // Normalize hostName and pattern by turning them into absolute domain names if they are not
      pattern += '.';
      return false;
    // least as long as the pattern because asterisk must match the whole left-most label and
 *  Licensed to the Apache Software Foundation (ASF) under one or more
    }
    result.addAll(altDnsNames);
        return true;
    if (hostName.length() < pattern.length()) {
        }

    // to the server certificate.
        Integer altNameType = (Integer) entry.get(0);
   */
    // yet absolute. This is needed because server certificates do not normally contain absolute
    List<String> altNames = getSubjectAltNames(certificate, ALT_IPA_NAME);
    // names or patterns, but they should be treated as absolute. At the same time, any hostName
    }
    // hostName and pattern are now absolute domain names.
        if (altNameType == type) {
    if (!hasDns) {
 *     http://www.apache.org/licenses/LICENSE-2.0

      // hostName does not end with the suffix
 *
    for (int i = 0, size = altNames.size(); i < size; i++) {
      return verify(host, (X509Certificate) certificates[0]);

/*
import java.security.cert.CertificateParsingException;
    return true;
    return VERIFY_AS_IP_ADDRESS.matcher(host).matches();
public final class OkHostnameVerifier implements HostnameVerifier {
 *  Unless required by applicable law or agreed to in writing, software
  @Override
      // Asterisk (*) is only permitted in the left-most domain name label and must be the only
    boolean hasDns = false;
          continue;

      // Invalid domain name
      Collection<?> subjectAltNames = certificate.getSubjectAlternativeNames();
      for (Object subjectAltName : subjectAltNames) {
   * is an approximation of Android's private InetAddress#isNumeric API.
  private static final Pattern VERIFY_AS_IP_ADDRESS = Pattern.compile(
    //    sub.test.example.com.
    }

      Certificate[] certificates = session.getPeerCertificates();
  }
          if (altName != null) {
      return result;
   */
    List<String> altNames = getSubjectAltNames(certificate, ALT_DNS_NAME);
    return result;
    if (!isAscii(host)) {
    //   www.android.com. matches www.android.com
   *        {@code *.android.com}.
          }
        : verifyHostName(host, certificate);
      X500Principal principal = certificate.getSubjectX500Principal();
            result.add(altName);
    //   www.android.com. matches www.android.com.

        if (altNameType == null) {
    }
    if (!pattern.endsWith(".")) {
  private boolean verifyHostName(String hostName, String pattern) {
        || hostName.endsWith("..")) {
import java.security.cert.X509Certificate;
    if (!pattern.startsWith("*.") || pattern.indexOf('*', 1) != -1) {
  public boolean verify(String host, SSLSession session) {
    }
      return false;
    return false;
    // hostName starts with a non-empty label. Thus, asterisk has to match one or more characters.
 *  contributor license agreements.  See the NOTICE file distributed with
import java.security.cert.Certificate;
    try {
   * matches strings like "a:.23" and "54" that are neither IP addresses nor
    }
    return verifyAsIpAddress(host)
 *  distributed under the License is distributed on an "AS IS" BASIS,
   * @param hostName lower-case host name.
 * Forked from OkHttp 2.5.0

        return verifyHostName(hostName, cn);
          String altName = (String) entry.get(1);
        if (entry == null || entry.size() < 2) {
    // Check that asterisk did not match across domain name labels.
      // Wildcard pattern for single-label domain name -- not permitted.
    int suffixStartIndexInHostName = hostName.length() - suffix.length();
    // WILDCARD PATTERN RULES:
  }
      // character in that label

 */
    if (!hostName.endsWith(suffix)) {
      hostName += '.';
   * hostnames; they will be verified as IP addresses (which is a more strict


import com.google.common.base.Ascii;
    if ("*.".equals(pattern)) {
      }

   */
      return false;
      if (ipAddress.equalsIgnoreCase(altNames.get(i))) {
    // Check length == 0 instead of .isEmpty() to support Java 5.
    }
   * verification).
        List<?> entry = (List<?>) subjectAltName;
    List<String> result = new ArrayList<>(altIpaNames.size() + altDnsNames.size());
    // Basic sanity checks
    List<String> altIpaNames = getSubjectAltNames(certificate, ALT_IPA_NAME);
    //    only character in that label (i.e., must match the whole left-most label).

    // 3. Wildcard patterns for single-label domain names are not permitted.
 */
      }
 *  The ASF licenses this file to You under the Apache License, Version 2.0
        ? verifyIpAddress(host, certificate)
    // hostName and pattern are now in lower case -- domain names are case-insensitive.
import javax.net.ssl.HostnameVerifier;
/*

   * addresses as strings containing only decimal digits and dots. This pattern
      return Collections.emptyList();

      return hostName.equals(pattern);

    } catch (CertificateParsingException e) {

    }
  @SuppressWarnings("MixedMutabilityReturnType")
 *  (the "License"); you may not use this file except in compliance with
 *  this work for additional information regarding copyright ownership.
  public static final OkHostnameVerifier INSTANCE = new OkHostnameVerifier();
