      Map<String, ?> domainNode = JsonUtil.getObject(trustDomainsNode, trustDomainName);
      }
      validatePathSegment(segment);
      }

    for (String trustDomainName : trustDomainsNode.keySet()) {
    for (List<?> altName : subjectAltNames) {
      if (rawCerts == null) {
        continue;
        break;
    checkArgument(!uri.contains("?"), "Spiffe Id must not contain query parameters");

      if (domainNode.size() == 0) {
import java.io.IOException;
    doInitialUriValidation(uri);
    }
          .getBytes(StandardCharsets.UTF_8));
    }

      this.sequenceNumbers = ImmutableMap.copyOf(sequenceNumbers);
  private static void validatePath(String path) {
        }
  /**
      return path;
            + "loading for trust domain '%s' failed.", trustDomainName), e);
    Map<String, List<X509Certificate>> trustBundleMap = new HashMap<>();
  /**
      if (rawCerts.size() != 1) {
      }
    private SpiffeId(String trustDomain, String path) {
/*
import java.io.InputStream;
      return sequenceNumbers;
    checkArgument(checkNotNull(certChain, "certChain").length > 0, "certChain can't be empty");
  }
            trustDomainName));
    validatePath(path);
    Object jsonObject = JsonParser.parse(json);
    public String getPath() {

        X509Certificate[] certsArray = certs.toArray(new X509Certificate[0]);
    }
    Map<String, ?> root = (Map<String, ?>)jsonObject;
      if (keysNode == null || keysNode.size() == 0) {
  private static final Integer URI_SAN_TYPE = 6;
      this.bundleMap = builder.build();
            .generateCertificates(stream);
  /**
    checkArgument(trustDomain.length() < 256, "Trust Domain maximum length is 255 characters");
    String domainAndPath = uri.substring(PREFIX.length());
      return;
 * and parse SPIFFE IDs.
  private static final String PREFIX = "spiffe://";
   *

 * Provides utilities to manage SPIFFE bundles, extract SPIFFE IDs from X.509 certificate chains,
        if (uri != null) {
import java.security.cert.CertificateException;

    for (Map<String, ?> keyNode : keysNode) {
    }
      String trustDomainName) {
      trustDomain = domainAndPath;
   * If any element of the JSON content is invalid or unsupported, an
            + "%s found. Certificate loading for trust domain '%s' failed.", rawCerts.size(),
      trustBundleMap.put(trustDomainName, extractCert(keysNode, trustDomainName));
      checkJwkEntry(keyNode, trustDomainName);

    }
              "'kty' parameter must be one of %s but '%s' "
      return Optional.absent();
  }
   * Loads a SPIFFE trust bundle from a file, parsing it from the JSON format.
    }
 *

import java.io.ByteArrayInputStream;
    checkArgument(!(pathSegment.equals(".") || pathSegment.equals("..")),
      return bundleMap;
  public static SpiffeId parse(String uri) {
    public ImmutableMap<String, ImmutableList<X509Certificate>> getBundleMap() {
      checkArgument(!path.isEmpty(), "Path must not include a trailing '/'");
  private static void doInitialUriValidation(String uri) {
import java.security.cert.CertificateFactory;
      }

      path =  "";
      String[] parts = domainAndPath.split("/", 2);
import com.google.common.collect.ImmutableSet;
  /**
    } else {
      }
    checkArgument(pathSegment.matches("[a-zA-Z0-9._-]+"),
    }
    private final String path;
      return Optional.absent();
   */
    String trustDomain;
    }
    String json = new String(Files.toByteArray(file), StandardCharsets.UTF_8);
      throw new IllegalArgumentException(
      if (URI_SAN_TYPE.equals(altName.get(0))) {
 */
   * Represents a SPIFFE trust bundle; that is, a map from trust domain to set of trusted
      }
 * you may not use this file except in compliance with the License.
      List<String> rawCerts = JsonUtil.getListOfStrings(keyNode, "x5c");
  private static List<X509Certificate> extractCert(List<Map<String, ?>> keysNode,
      throws CertificateParsingException {
    if (!domainAndPath.contains("/")) {

   * certificates. Only trust domain's sequence numbers and x509 certificates are supported.
    @SuppressWarnings("unchecked")
      ImmutableMap.Builder<String, ImmutableList<X509Certificate>> builder = ImmutableMap.builder();

    if (uri == null) {
    validateTrustDomain(trustDomain);
  private static final String USE_PARAMETER_VALUE = "x509-svid";
            + " ([a-zA-Z0-9.-_])");
        builder.put(entry.getKey(), ImmutableList.copyOf(entry.getValue()));
    if (path.isEmpty()) {
    List<X509Certificate> result = new ArrayList<>();
          use, trustDomainName));
import java.util.Map;
        trustBundleMap.put(trustDomainName, Collections.emptyList());
        result.add(certsArray[0]);
import java.util.Collections;
      List<Map<String, ?>> keysNode = JsonUtil.getListOfObjects(domainNode, "keys");

    checkArgument(checkNotNull(uri, "uri").length() > 0, "Spiffe Id can't be empty");
import static com.google.common.base.Preconditions.checkArgument;
public final class SpiffeUtil {

      trustDomain = parts[0];
    public String getTrustDomain() {
import java.util.Collection;
   * success, returns parsed TrustDomain and Path.
        continue;
}
  }
import java.security.cert.Certificate;
    checkNotNull(trustDomainsNode, "Mandatory trust_domains element is missing");
      }
    if (!path.isEmpty()) {
   * @see <a href="https://github.com/spiffe/spiffe/blob/master/standards/SPIFFE-ID.md">Standard</a>
      throw new IllegalArgumentException(String.format("'kid' parameter must not be set. "
   * @see <a href="https://github.com/spiffe/spiffe/blob/main/standards/SPIFFE_Trust_Domain_and_Bundle.md">JSON format</a>
    return new SpiffeId(trustDomain, path);
        + PREFIX);
   *
import com.google.common.base.Splitter;
        "Individual path segments must contain only letters, numbers, dots, dashes, and underscores"
   * @param certChain certificate chain to extract SPIFFE ID from
        assert certsArray.length == 1;
 * Unless required by applicable law or agreed to in writing, software

   */

      throw new IllegalArgumentException(String.format("'use' parameter must be '%s' but '%s' "
    for (String segment : Splitter.on("/").split(path)) {
              KTY_PARAMETER_VALUES, kty, trustDomainName));
      InputStream stream = new ByteArrayInputStream((CERTIFICATE_PREFIX + rawCerts.get(0) + "\n"
        Map<String, List<X509Certificate>> trustDomainMap) {
    }

 * distributed under the License is distributed on an "AS IS" BASIS,
 *
package io.grpc.internal;
 * Copyright 2024 The gRPC Authors
        uri = (String) altName.get(1);

import java.nio.charset.StandardCharsets;
        Collection<? extends Certificate> certs = CertificateFactory.getInstance("X509")
 * Licensed under the Apache License, Version 2.0 (the "License");
  public static Optional<SpiffeId> extractSpiffeId(X509Certificate[] certChain)
      this.path = path;
        trustBundleMap.put(trustDomainName, Collections.emptyList());
    return result;
    }
                  + "found. Certificate loading for trust domain '%s' failed.",
        throw new IllegalArgumentException(String.format("Exactly 1 certificate is expected, but "
 */
import java.util.Locale;
              + "found. Certificate loading for trust domain '%s' failed.", USE_PARAMETER_VALUE,
   * @see <a href="https://github.com/spiffe/spiffe/blob/main/standards/SPIFFE_Trust_Domain_and_Bundle.md#4-spiffe-bundle-format">Standard</a>
    checkArgument(!uri.contains("#"), "Spiffe Id must not contain query fragments");
import static com.google.common.base.Preconditions.checkNotNull;

   * {@link IllegalArgumentException} is thrown and the entire Bundle is considered invalid.
 * limitations under the License.
  }
import com.google.common.io.Files;
    }
  public static final class SpiffeBundle {
  private static final String CERTIFICATE_SUFFIX = "-----END CERTIFICATE-----";
          throw new IllegalArgumentException("Multiple URI SAN values found in the leaf cert.");
    checkArgument(!pathSegment.isEmpty(), "Individual path segments must not be empty");

    if (subjectAltNames == null) {
    public ImmutableMap<String, Long> getSequenceNumbers() {
      throw new IllegalArgumentException(
    return Optional.of(parse(uri));
        continue;
  }
import java.util.HashMap;
import java.security.cert.CertificateParsingException;
 * See the License for the specific language governing permissions and
              + "Certificate loading for trust domain '%s' failed.", trustDomainName));
   * Parses a URI string, applies validation rules described in SPIFFE standard, and, in case of

import com.google.common.collect.ImmutableList;
   */
    private final String trustDomain;
      }
    if (use == null || !use.equals(USE_PARAMETER_VALUE)) {
import com.google.common.collect.ImmutableMap;
    Map<String, ?> trustDomainsNode = JsonUtil.getObject(root, "trust_domains");
   * @param uri a String representing a SPIFFE ID

   *
    checkArgument(!path.endsWith("/"), "Path must not include a trailing '/'");
  private static void validateTrustDomain(String trustDomain) {
 *
    }
    return trustDomainsNode;
    }
    Map<String, Long> sequenceNumbers = new HashMap<>();

      Long sequenceNumber = JsonUtil.getNumberAsLong(domainNode, "spiffe_sequence");
      path = parts[1];
      this.trustDomain = trustDomain;
  private static Map<String, ?> readTrustDomainsFromFile(String filePath) throws IOException {
 * @see <a href="https://github.com/spiffe/spiffe/blob/master/standards/SPIFFE-ID.md">Standard</a>
      path = "/" + path;
    if (jwkNode.containsKey("kid")) {
    checkArgument(trustDomainsNode.size() > 0, "Mandatory trust_domains element is missing");
import java.util.ArrayList;
    if (!(jsonObject instanceof Map)) {
    }

          String.format(
              + (jsonObject == null ? null : jsonObject.getClass()));
   * @param trustBundleFile the file path to the JSON file containing the trust bundle
   * @see <a href="https://github.com/spiffe/spiffe/blob/main/standards/X509-SVID.md#61-publishing-spiffe-bundle-elements">JWK entry format</a>
    }
          + CERTIFICATE_SUFFIX)
  }
          "SPIFFE Trust Bundle should be a JSON object. Found: "
        "Trust Domain must contain only letters, numbers, dots, dashes, and underscores"
/**
    String path;

    }
  }
  private static final ImmutableSet<String> KTY_PARAMETER_VALUES = ImmutableSet.of("RSA", "EC");
import java.io.File;
    File file = new File(checkNotNull(filePath, "trustBundleFile"));
    private SpiffeBundle(Map<String, Long> sequenceNumbers,
    checkArgument(uri.toLowerCase(Locale.US).startsWith(PREFIX), "Spiffe Id must start with "

import com.google.common.base.Optional;
  }
        throw new IllegalArgumentException(String.format("Certificate can't be parsed. Certificate "
    checkArgument(uri.length() <= 2048, "Spiffe Id maximum length is 2048 characters");
    String kty = JsonUtil.getString(jwkNode, "kty");
      for (Map.Entry<String, List<X509Certificate>> entry : trustDomainMap.entrySet()) {
   * In case of success, returns {@link SpiffeBundle}.
    }
import java.security.cert.X509Certificate;
   */
   */
      sequenceNumbers.put(trustDomainName, sequenceNumber == null ? -1L : sequenceNumber);
    String use = JsonUtil.getString(jwkNode, "use");
  private static void checkJwkEntry(Map<String, ?> jwkNode, String trustDomainName) {
  }
  }
    String uri = null;
    if (kty == null || !KTY_PARAMETER_VALUES.contains(kty)) {
  private static void validatePathSegment(String pathSegment) {
      try {
    private final ImmutableMap<String, Long> sequenceNumbers;
      } catch (CertificateException e) {
  private static final String CERTIFICATE_PREFIX = "-----BEGIN CERTIFICATE-----\n";
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
   * Represents a SPIFFE ID as defined in the SPIFFE standard.
            + " ([a-z0-9.-_])");
    // Search for the unique URI SAN.
    return new SpiffeBundle(sequenceNumbers, trustBundleMap);

    checkArgument(trustDomain.matches("[a-z0-9._-]+"),
    checkArgument(!trustDomain.isEmpty(), "Trust Domain can't be empty");
  }
  /**
    private final ImmutableMap<String, ImmutableList<X509Certificate>> bundleMap;
 *     http://www.apache.org/licenses/LICENSE-2.0
  public static class SpiffeId {
        "Individual path segments must not be relative path modifiers (i.e. ., ..)");
      return trustDomain;
    }
import java.util.List;
    Collection<List<?>> subjectAltNames = certChain[0].getSubjectAlternativeNames();
    }

  public static SpiffeBundle loadTrustBundleFromFile(String trustBundleFile) throws IOException {
  private SpiffeUtil() {}
 * You may obtain a copy of the License at
   * Returns the SPIFFE ID from the leaf certificate, if present.
    Map<String, ?> trustDomainsNode = readTrustDomainsFromFile(trustBundleFile);
      if (altName.size() < 2 ) {

   * @see <a href="https://datatracker.ietf.org/doc/html/rfc7517#appendix-B">x5c (certificate) parameter</a>
