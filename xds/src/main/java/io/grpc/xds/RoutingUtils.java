      return pathMatcher.caseSensitive()
  /**
    return pathMatcher.regEx().matches(fullMethodName);
   * <li>A single asterisk (*) matches any domain.</li>
            selected = true;
    Metadata.Key<String> key;
    //  3. Prefix domain wildcards: ``foo.*`` or ``foo-*``.
    try {
    if (headerName.endsWith(Metadata.BINARY_HEADER_SUFFIX)) {
   */

    boolean exactMatchFound = false;  // true if a virtual host with exactly matched domain found
import io.grpc.Metadata;
    if (index != 0 && index != pattern.length() - 1) {
import javax.annotation.Nullable;
  }
 *
import io.grpc.xds.VirtualHost.Route.RouteMatch.PathMatcher;
  static VirtualHost findVirtualHostForHostName(List<VirtualHost> virtualHosts, String hostName) {
    //  2. Suffix domain wildcards: ``*.foo.com`` or ``*-bar.foo.com``.
    //
      // Not a wildcard pattern -- hostName and pattern must match exactly.
 *
 */
    checkArgument(pattern.length() != 0 && !pattern.startsWith(".") && !pattern.endsWith("."),
    }
    }
    if (pattern.length() == 1) {
  static boolean matchRoute(RouteMatch routeMatch, String fullMethodName,

import io.grpc.xds.VirtualHost.Route.RouteMatch;
    for (HeaderMatcher headerMatcher : routeMatch.headerMatchers()) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    return fraction == null || random.nextInt(fraction.denominator()) < fraction.numerator();
    }
          targetVirtualHost = vHost;
    }

  }

      }
      return hostName.equals(pattern);
   * case-insensitive.
    }
    checkArgument(hostName.length() != 0 && !hostName.startsWith(".") && !hostName.endsWith("."),
   * Returns the {@link VirtualHost} with the best match domain for the given hostname.
// TODO(chengyuanzhang): clean up implementations in XdsNameResolver.
      return null;
   * </ol>
    int matchingLen = -1; // longest length of wildcard pattern that matches host name
import java.util.Locale;
      return false;
    // match one or more characters.
  private static String getHeaderValue(Metadata headers, String headerName) {
import io.grpc.xds.internal.Matchers.HeaderMatcher;
import static com.google.common.base.Preconditions.checkArgument;

        if (selected) {
      }
    pattern = pattern.toLowerCase(Locale.US);
          } else if (domain.length() == matchingLen && domain.startsWith("*")) { // suffix matching
  /**
final class RoutingUtils {
   * <ol>
    }
   */
   *     but not both.</li>
    FractionMatcher fraction = routeMatch.fractionMatcher();
        boolean selected = false;
    }

    if (pattern.indexOf('*', index + 1) != -1) {
      key = Metadata.Key.of(headerName, Metadata.ASCII_STRING_MARSHALLER);
    // Wildcard pattern

      if (exactMatchFound) {
        && hostName.startsWith(pattern.substring(0, pattern.length() - 1));
          if (!domain.contains("*")) { // exact matching
    if (headerName.equals("content-type")) {
   * <li>Asterisk (*) is only permitted in the left-most or the right-most part of the pattern,
 * Copyright 2021 The gRPC Authors

    return values == null ? null : Joiner.on(",").join(values);
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
    }

package io.grpc.xds;
        }
    if (!matchPath(routeMatch.pathMatcher(), fullMethodName)) {
          ? pathMatcher.path().equals(fullMethodName)
            targetVirtualHost = vHost;
    }
import io.grpc.xds.internal.Matchers.FractionMatcher;
          }
      Metadata headers, ThreadSafeRandom random) {

    if (pathMatcher.path() != null) {
          matchingLen = domain.length();
 * See the License for the specific language governing permissions and
    //  The longest wildcards match first.

 * Utilities for performing virtual host domain name matching and route matching.
            break;
   * Returns {@code true} iff {@code hostName} matches the domain name {@code pattern} with
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    Iterable<String> values = headers.getAll(key);
    }

    if (!pattern.contains("*")) {
      return false;
   * <p>Wildcard pattern rules:
  private static boolean matchPath(PathMatcher pathMatcher, String fullMethodName) {
    } else if (pathMatcher.prefix() != null) {
import java.util.List;
    // Pattern matches hostname if suffix matching succeeds.
    } catch (IllegalArgumentException e) {
      return pathMatcher.caseSensitive()
            selected = true;
  }
    int index = pattern.indexOf('*');
      return "application/grpc";

          : pathMatcher.path().equalsIgnoreCase(fullMethodName);
   * headers.
import com.google.common.base.Joiner;

    VirtualHost targetVirtualHost = null;  // target VirtualHost with longest matched domain
      return true;
    //  Assuming only a single virtual host in the entire route configuration can match
      if (!headerMatcher.matches(getHeaderValue(headers, headerMatcher.name()))) {

        "Invalid host name");
  }
      return null;
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
      return false;
 * Unless required by applicable law or agreed to in writing, software

        break;
  // Prevent instantiation.
      }
  }
    // HostName must be at least as long as the pattern because asterisk has to
}
 */
      return true;
          ? fullMethodName.startsWith(pathMatcher.prefix())
    // At most one asterisk (*) is allowed.
          } else if (domain.length() > matchingLen) { // longer matching pattern
    }
          : fullMethodName.toLowerCase(Locale.US).startsWith(
    //  1. Exact domain names: ``www.foo.com``.
    //  on ``*`` and a domain must be unique across all virtual hosts.
      // Prefix matching fails.
    hostName = hostName.toLowerCase(Locale.US);
        "Invalid pattern/domain name");
  private RoutingUtils() {
    return targetVirtualHost;

    // hostName and pattern are now in lower case -- domain names are case-insensitive.
      for (String domain : vHost.domains()) {
    return index == pattern.length() - 1
        }

      return false;
              pathMatcher.prefix().toLowerCase(Locale.US));
        return false;
    // Domain search order:
    for (VirtualHost vHost : virtualHosts) {
   */
 * limitations under the License.
  private static boolean matchHostName(String hostName, String pattern) {
    // Asterisk can only match prefix or suffix.
    //  4. Special wildcard ``*`` matching any domain.
 *
/**
   *
 * You may obtain a copy of the License at
    }
  @Nullable
        if (matchHostName(hostName, domain)) { // matching
    if (hostName.length() < pattern.length()) {
            exactMatchFound = true;
    if (index == 0 && hostName.endsWith(pattern.substring(1))) {
  /**
   * Returns {@code true} iff the given {@link RouteMatch} matches the RPC's full method name and
/*
 * you may not use this file except in compliance with the License.
  @Nullable
