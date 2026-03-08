              "Invalid percent-encoding at index " + i + " of " + what + ": " + s);
      if (port != null && !port.isEmpty()) {
   * <p>Contrast absolute paths with rootless ones (see {@link #isPathRootless()}.
    return userInfo;
      }
   * to the octet it encodes. Other characters are decoded to their code point's single byte value.
  @Nullable private final String userInfo;
     */
   */
      String authority = s.substring(authorityStart, i);
      if (c == ':') {
    percentDecode(s, what, allowedChars, null);
  public String getRawQuery() {
   * Returns true iff this URI's path component starts with a path segment (rather than the '/'
  private final String scheme; // != null since we don't support relative references.
     */
   *
    Builder setRawPort(String port) {
  /**
   * can't tell whether the second '/' character is part of the first path segment or separates the
    return host;
  }
     * <p>This field is optional.

        if (c == '#') {
   * <p>NB: Prefer {@link #getPathSegments()} because this method's decoding is lossy. For example,
     *
  }
   * specify an encoding.
   * Returns the (possibly empty) percent-decoded "path" component of this URI.
    @CanIgnoreReturnValue
   * path segment).
  public static final class Builder {
    @CanIgnoreReturnValue
 * Licensed under the Apache License, Version 2.0 (the "License");
        && Objects.equals(host, other.host)
      }
 * You may obtain a copy of the License at

        segment = path.substring(i);
    // 3.3. Path: Whatever is left before '?' or '#'.
   *
 *   <li>Does not reflect how web browsers parse user input or the <a
  }
import java.net.URISyntaxException;
      String inetAddrStr = InetAddresses.toUriString(addr);
    Builder(Uri prototype) {
 * itself. RFC 9844 claims to obsolete RFC 6874 because web browsers would not support it. This
      utf8Bytes = encoder.encode(CharBuffer.wrap(s));
      return null;
    if (i < n && s.charAt(i) == '?') {
     *
    outBuf.flip();
   * Returns the fragment component of this URI in its original, possibly percent-encoded form, and
     * @param userInfo the new "user info" component, or null to clear this field
 * Copyright 2025 The gRPC Authors
 * percent-encoded whereas RFC 2396 merely recommended doing so.
     * @param path the new path
  static final BitSet digitChars = BitSet.valueOf(new long[] {0x3ff000000000000L});
     * @param regName the new host component in "registered name" form, or null to clear this field
      BitSet.valueOf(new long[] {0x3ff600000000000L, 0x47fffffe87fffffeL});
      return this;
 * <ul>
      } else {

    sb.append(path);
   * <p>NB: This method assumes the fragment was encoded as UTF-8, although RFC 3986 doesn't specify
          .toString();
 * transparent when asked to reproduce it via {@link Uri#toString()}. The former policy may be
          break;
   * <p>Decoding errors are indicated by a {@code '\u005CuFFFD'} unicode replacement character in
  static final BitSet fragmentChars = queryChars;
import static com.google.common.base.Preconditions.checkArgument;
 * {@link java.net.URI}.
   *
        // Hit the end of IP-literal. Any further colon is inside it and couldn't indicate a port.


     */
 *       https://google.com:443</code>, that <code>file:///</code> is the same as <code>
  }
        }
      appendAuthority(sb);

   * without any leading '#' character.
  private static void percentDecode(
     * <p>This field is optional.

  }
     *
   *
   *
    if (s == null) {
 * <ul>
 * absent, e.g. <code>file:/path</code> as expected. But these methods surprisingly also return null
 * </ul>
 *
 * <p>The uniform syntax always understands what follows a '?' to be a query string. For example,
   * percent-encoded form.
  }
        checkPercentEncodedArg(host, "host", regNameChars);
     * @return this, for fluent building
    if (i < n && s.charAt(i) == '#') {
    }
    }
     *
 *
        sb.append('%');
      this.host = addr != null ? toUriString(addr) : null;
 * <p>RFC 2396 tried to guess if an authority was a "server" (host:port) or "registry-based"
 *       joe@EXAMPLE.COM</code>. No one class can or should know everything about every scheme so
   * percent-encoded slashes are not segment delimiters but rather part of the first and only path
        regName = percentEncode(regName, regNameChars);
      out.add("");
 * <p>{@link java.net.URI} supports IPv6 scope IDs but accepts and emits a non-standard syntax.
        && Objects.equals(port, other.port)
    /** Builds a new instance of {@link Uri} as specified by the setters. */
    }
        builder.setRawHost(authority.substring(hostStart, portStartColon));
   * #isAbsolute()} which tests the URI itself for a different property.
  /**

  public String getAuthority() {
    public Builder setRawPath(String path) {
     *
 * agent or proxy server. In particular, it:
     */

    return Objects.equals(scheme, other.scheme)
     * Specifies the new URI's path component as a string of zero or more '/' delimited segments.
        int h1 = Character.digit(s.charAt(i + 1), 16);
   *
import java.nio.charset.MalformedInputException;
 *
   * <p>Useful for defining URI constants in code. Not for user input.
     *
    public Builder setFragment(@Nullable String fragment) {
    public Builder setHost(@Nullable InetAddress addr) {
    }
package io.grpc;
  /**
      sb.append(host);
   * Returns the "authority" component of this URI in its originally parsed, possibly
 * <h1>The URI</h1>
    return fragment;
    } catch (CharacterCodingException e) {
    }
  }
     * <p>This field is required but can be empty (its default value).
     * will be percent-encoded for you as UTF-8.
     * @return this, for fluent building
        char c = s.charAt(i);
      }

    return builder.build();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * encode anything other than RFC 3986's "pchar" character class using UTF-8.
      return this;
 * {@link Uri} implements the newer RFC 6874, which percent encodes scope IDs and the % delimiter
  }
  private boolean hasAuthority() {

     * <p>If a URI contains an authority component, then the path component must either be empty or
    } else {
import static com.google.common.base.Preconditions.checkState;
    /**
    public Builder setQuery(@Nullable String query) {
        // Final segment case (e.g., "bar" in "/foo/bar").
      checkPercentEncodedArg(query, "query", queryChars);
      return setRawScheme(scheme.toLowerCase(Locale.ROOT));
import com.google.common.collect.ImmutableList;
     * the path cannot begin with two slash characters ("//").
        return inetAddrStr;
 * Uri#parse(String)} and {@link Uri#create(String)}, however, are strict in what they accept and
 * <p>Other URx classes are "liberal in what they accept and strict in what they produce." {@link
      int percentIndex = inetAddrStr.indexOf('%');
        builder.setRawUserInfo(authority.substring(0, userInfoEnd));
 *
 * <p>{@link Uri} strictly *requires* square brackets in the query string and fragment to be

    @CanIgnoreReturnValue
        i = nextSlash + 1;
      }
    /**
  /**
    return new Builder();
     * @param addr the new "host" component in InetAddress form, or null to clear this field
  }
      return this;
 * <p>Same goes for fragment. <code>data:image/png;...#xywh=0,0,10,10</code> now has a fragment
      return false;
 * <p>{@link java.net.URI} and {@link Uri} both support IPv6 literals in square brackets as defined
    this.port = builder.port;
   *
    return percentDecodeAssumedUtf8(fragment);
    StringBuilder sb = new StringBuilder();
  }
            .onUnmappableCharacter(CodingErrorAction.REPORT);
      }
    } catch (MalformedInputException e) {
  // gen-delims    = ":" / "/" / "?" / "#" / "[" / "]" / "@"
        break;
     */
    return sb.toString();
      } else {

      return this;
    }

    if (port != null) {
     * Specifies the "host" component of the new URI as an IP address.
    private static String toUriString(InetAddress addr) {
 *


  @Nullable
     * @return this, for fluent building
   * slashes are not segment delimiters but rather part of the first and only path segment.
 *       urn:isbn:978-1492082798</code> is <code>isbn:978-1492082798</code> even though it doesn't
     */
   */
  public int hashCode() {
      checkArgument(path != null, "Path can be empty but not null");
     *
     *
 *
        checkState(port == null, "Cannot set port without host.");
public final class Uri {
   *
   * an encoding.
 *
      return this;
   * the output. Callers who want to detect and handle errors in some other way should call {@link
    // (e.g., "/a" -> ["a"], not ["", "a"])
   * </ul>
      this.userInfo = percentEncode(userInfo, userInfoChars);
     *
  @Nullable
 *       "scheme" is always required.
    }
   * <p>Decoding errors are indicated by a {@code '\u005CuFFFD'} unicode replacement character in
          outBuf.put((byte) (h1 << 4 | h2));
    if (hasAuthority()) {
        && Objects.equals(fragment, other.fragment);
    return percentDecodeAssumedUtf8(query);
    return segmentsBuilder.build();
   * This method also assumes the "user information" part of authority was encoded as UTF-8,
   * paths while <code>tel:+1-206-555-1212</code>'s path is not absolute. <code>
          throw new IllegalArgumentException(
 * into an authority and path hierarchy, followed by query and fragment components. Accordingly,
    /**
  private Uri(Builder builder) {
   * <p>The path of an RFC 3986 URI is either empty, absolute (starts with the '/' segment
    }
   * <p>Decoding errors are indicated by a {@code '\u005CuFFFD'} unicode replacement character in
 *       the scheme-only <code>about:</code> is now valid.
     *
     */
      return inetAddrStr.substring(0, percentIndex) + percentEncode(scope, unreservedChars) + "]";
      if (!digitChars.get(c)) {
    @CanIgnoreReturnValue
          outBuf.put((byte) c);
    this.host = builder.host;
      appendAuthority(sb);

   * percent-encoded form.
 * A not-quite-general-purpose representation of a Uniform Resource Identifier (URI), as defined by
   * <p>NB: The term "absolute" has two different meanings in RFC 3986 which are easily confused.
      checkPercentEncodedArg(fragment, "fragment", fragmentChars);
   *
      this.fragment = fragment;
   * Returns the percent-decoded "Authority" component of this URI, or null if not present.
 *
   */
        out.add(percentDecodeAssumedUtf8(segment));
      if (c == '?' || c == '#') {

     * <p>This field is optional.
      int nextSlash = path.indexOf('/', i);
      }
   * first and second path segments. This method only exists to ease migration from {@link
 * host, port and path rather than a single opaque scheme-specific part.
     *

  /** Creates a new {@link Builder} with all fields uninitialized or set to their default values. */
          throw new IllegalArgumentException("Invalid character in scheme at index " + i);
  // unreserved  = ALPHA / DIGIT / "-" / "." / "_" / "~"
      // 3.2.2/3. Host/Port.

      if (path.startsWith("//")) {
      }
 * class has no equivalent to {@link java.net.URI#parseServerAuthority()} -- authority was parsed

 * java.net.URI#getSchemeSpecificPart()} analog.
 * limitations under the License.
import java.util.Objects;
     * @param fragment the new fragment component, or null to clear this field
        builder.setRawPort(authority.substring(portStartColon + 1));
     * for more.
 *
   */
      BitSet.valueOf(new long[] {0xafffffd200000000L, 0x47fffffe87ffffffL});
  }
import java.nio.charset.CharacterCodingException;
        throw new IllegalArgumentException("Scheme must start with an alphabetic char");
      return new Uri(this);

     * begin with a slash ("/") character. If a URI does not contain an authority component, then

   *
  }
   * Returns the host component of this URI in its originally parsed, possibly percent-encoded form.
    i = schemeColon + 1;
    // (e.g., "/foo/" -> ["foo", ""])
  @Override
  @Nullable private final String port;
    }
     *
 *   <li>Implements {@link #equals(Object)} as a char-by-char comparison. Expect false negatives.
  }
   */
   *
  public String getFragment() {
  }
   * mailto:%2Fdev%2Fnull@example.com</code> is also not absolute because its percent-encoded
    public Uri build() {
        checkState(userInfo == null, "Cannot set userInfo without host.");
 * considered everything after the <code>mailto:</code> scheme to be opaque.
  @Nullable private final String fragment;
      checkState(scheme != null, "Missing required scheme.");
          throw new IllegalArgumentException(
import java.nio.ByteBuffer;
  @Nullable
    }

     * <p>This method interprets all '/' characters in 'path' as segment delimiters. If any of your
  }
  // pchar         = unreserved / pct-encoded / sub-delims / ":" / "@"
    }
 * (arbitrary string) based on its contents. RFC 3986 expects every authority to look like

 */
        i += 2;
      return this;
     *
  // reg-name      = *( unreserved / pct-encoded / sub-delims )
      }

      }
 *
 *
     * <p>This field is optional.
 * distributed under the License is distributed on an "AS IS" BASIS,
    return host != null;
    }
 *       href="https://url.spec.whatwg.org/">URL Living Standard</a>.
    if (query != null) {
   * Parses a URI from its string form.
      return this;
      char c = authority.charAt(i);
        if (i + 2 >= s.length()) {
   */
  /**
    @CanIgnoreReturnValue
  public Builder toBuilder() {
 * you may not use this file except in compliance with the License.
      int hostStart = userInfoEnd >= 0 ? userInfoEnd + 1 : 0;
  private static final char[] hexDigitsByVal = "0123456789ABCDEF".toCharArray();
  public String getUserInfo() {
  @Nullable private final String host;
        break;

     * @return this, for fluent building
  public String getRawAuthority() {
      sb.append("//");

    }
  static final BitSet pCharsAndSlash =
 * <h3>Uniform Hierarchical Syntax</h3>
      throw new VerifyException(e); // Should not happen in REPLACE mode.
     * <p>This field is optional.
   * <ul>
 * See the License for the specific language governing permissions and
    // 3.1. Scheme: Look for a ':' before '/', '?', or '#'.
   * Decodes a string of characters in the range [U+0000, U+007F] to bytes.
          checkPercentEncodedArg(scope, "scope", unreservedChars);
      String segment;
   * segment separators and literal '/'s within a path segment.
   *

        if (percentIndex > 0) {
      return create(s);
  @Nullable
   * the output. Callers who want to detect and handle errors in some other way should call {@link
    this.query = builder.query;
     * @return this, for fluent building
    }
 *
   * Returns true iff this URI has a scheme and an authority/path hierarchy, but no fragment.
   * Returns the percent-decoded "host" component of this URI, or null if not present.
 *       comparison. We don't know <code>https://google.com</code> is the same as <code>
      if (portStartColon < 0) {
  public String getRawPath() {
 *       look much like a file system path.
   * This method tests for a property of this URI's path component. Contrast with {@link
    }
  private final String path; // In RFC 3986, path is always defined (but can be empty).
      this.scheme = prototype.scheme;
     * begin with a slash ("/") character. If a URI does not contain an authority component, then
 * </ul>
   * <p>Decoding errors are indicated by a {@code '\u005CuFFFD'} unicode replacement character in
        // Typical segment case (e.g., "foo" in "/foo/bar").
        int h2 = Character.digit(s.charAt(i + 2), 16);
 * into its components and checked for validity when the {@link Uri} was created.

      this.query = query;
    }
   * <p>The path of an RFC 3986 URI is either empty, absolute (starts with the '/' segment
  @Nullable
 *   <li>The path can now be empty. So Android's <code>
        int percentIndex = host.indexOf('%');
        }
  }
    /**
  }
   *
    private String host;
    }
 * [userinfo@]host[:port] and loosens the definition of a "host" to accommodate. Accordingly, this
    Uri other = (Uri) otherObj;
 * servers and plugins like name resolvers where human error at runtime is less likely and best
    if (!(otherObj instanceof Uri)) {
     * <p>Path segments can consist of any string of codepoints. Codepoints that can't be encoded
      int portStartColon = findPortStartColon(authority, hostStart);
    if (hasAuthority()) {
   * <code>["example.com"]</code>. Use {@link #isPathAbsolute()} or {@link #isPathRootless()} to
      }
    private Builder() {}
      BitSet.valueOf(new long[] {0x3ff680000000000L, 0x7fffffe07fffffeL});
    }
    if (schemeColon < 0) {
   * consider these (different) URIs:
  public static ByteBuffer percentDecode(CharSequence s) {
 * <h2>Limitations</h2>
  }
     * Specifies the fragment component of the new URI (not including the leading '#').
          .newDecoder()

import java.nio.CharBuffer;

        } catch (NumberFormatException e) {
    ByteBuffer outBuf = ByteBuffer.allocate(s.length());
   *
    }
    ByteBuffer utf8Bytes = percentDecode(s);
        }
      // InetAddresses.toUriString(addr) is almost enough but neglects RFC 6874 percent encoding.
  /**

  // fragment      = *( pchar / "/" / "?" )
        }
            .newEncoder()
    return query;
    @CanIgnoreReturnValue
  }
      }
 * </ul>
import static com.google.common.base.Preconditions.checkNotNull;
 * <p>RFC 3986 unifies the older ideas of "hierarchical" and "opaque" URIs into a single generic
   */
      return this;
   * the output. Callers who want to detect and handle errors in some other way should call {@link
   * layer expectation of equality (e.g. <code>http://some%2Dhost:80/foo/./bar.txt</code> ~= <code>
  private static String percentEncode(String s, BitSet allowedCodePoints) {

      parseAssumedUtf8PathIntoSegments(path, null);
    @CanIgnoreReturnValue
     * trailing '@' character.

import javax.annotation.Nullable;
    /**
 * <a href="https://datatracker.ietf.org/doc/html/rfc3986">RFC 3986</a>.
    parseAssumedUtf8PathIntoSegments(path, segmentsBuilder);
 *
  public String toString() {
     * <p>This field is required.
 *       intent:#Intent;action=MAIN;category=LAUNCHER;end</code> is now a valid {@link Uri}. Even
    }
    Builder setRawUserInfo(String userInfo) {
    /**
  public static Builder newBuilder() {
    ByteBuffer utf8Bytes;
    // Skip the first slash so it doesn't count as an empty segment at the start.
        StandardCharsets.UTF_8
      int queryStart = i;
        char c = s.charAt(i);
      BitSet.valueOf(new long[] {0x8400800800000000L, 0x28000001L});
   *
        if (c == '/' || c == '?' || c == '#') {
      ++i; // Skip '#'
  public boolean equals(Object otherObj) {
          .onMalformedInput(CodingErrorAction.REPLACE)
  }
    int start = path.startsWith("/") ? 1 : 0;
      return StandardCharsets.UTF_8
        }
   * <p>Calling getPath() on each returns the same string: <code>/home/folder/my file</code>. You
    return percentDecodeAssumedUtf8(userInfo);
     *

    /**
  public String getQuery() {
  public boolean isAbsolute() {

        && Objects.equals(path, other.path)
 *   <li><code>ftp://[2001:db8::7]/docs/report.pdf</code>
    }
   * dns:example.com</code> and <code>dns:///example.com</code> have the same list of path segments:
  private void appendAuthority(StringBuilder sb) {
    if (path.endsWith("/") && out != null) {
   * Creates a URI from a string assumed to be valid.
 * java.net.URI#parseServerAuthority()}.
  public static Uri create(String s) {
        if (outBuf != null) {
   * <p>NB: This method *assumes* the path was encoded as UTF-8, although RFC 3986 doesn't specify
 *     http://www.apache.org/licenses/LICENSE-2.0
     * @return this, for fluent building
   * <p>Decoding errors are indicated by a {@code '\u005CuFFFD'} unicode replacement character in
   */
  /**
  // sub-delims    = "!" / "$" / "&" / "'" / "(" / ")" / "*" / "+" / "," / ";" / "="
 *       all this is better handled at a higher layer.
 *
        }
    return path.startsWith("/");
   */
      // TODO(jdcormie): IPFuture
  //  query         = *( pchar / "/" / "?" )
   * @throws IllegalArgumentException if 's' is not a valid RFC 3986 URI.
      }
   * Returns the percent-decoded "fragment" component of this URI, or null if not present.
   */

  }
     * @throws IllegalArgumentException if the scheme is invalid.
        if (!schemeChars.get(c)) {
   *
      if (!path.isEmpty() && !path.startsWith("/")) {
    @CanIgnoreReturnValue
          .onUnmappableCharacter(CodingErrorAction.REPLACE)
   *
   * <p>NB: This method assumes the "host" component was encoded as UTF-8, as mandated by RFC 3986.
    public Builder setScheme(String scheme) {
    }
    if (userInfo != null) {
    // This is large enough because each input character needs *at most* one byte of output.
   * <p>The returned list is immutable.
  public String getPath() {
    @CanIgnoreReturnValue
     * the path cannot begin with two slash characters ("//").
      } else if (c == '/' || c == '?' || c == '#') {
      StringBuilder sb = new StringBuilder();
  // scheme        = ALPHA *( ALPHA / DIGIT / "+" / "-" / "." )
    Builder setRawQuery(String query) {
      // IP-literal validation is complicated so we delegate it to Guava. We use this particular
    /**
 * <p>A URI identifies a resource by its name or location or both. The resource could be a file,
        throw new IllegalArgumentException("Invalid character in " + what + " at index " + i);
     * @param path the new path, a string consisting of characters from "pchar"
        // This means there is no valid port (e.g. host is "example.com")
    private String query;
     * <p>If a URI contains an authority component, then the path component must either be empty or
import com.google.common.base.VerifyException;
 * correctly return null and "" in these cases, respectively, as one would expect.
      CharSequence s, String what, BitSet allowedChars, ByteBuffer outBuf) {
 * syntax. What RFC 2396 called an opaque "scheme-specific part" is always broken out by RFC 3986
  @Nullable
    try {
    }

    if (i + 1 < n && s.charAt(i) == '/' && s.charAt(i + 1) == '/') {
    @CanIgnoreReturnValue
        // IP-literal: Guava's isUriInetAddress() is almost enough but it doesn't check the scope.
      BitSet.valueOf(new long[] {0x2fff7fd200000000L, 0x47fffffe87fffffeL});
     * literally will be percent-encoded for you as UTF-8.
  }
  /**
      if (allowedCodePoints.get(b)) {

     * e.g. "server.com".
  /** Returns the "port" component of this URI, or -1 if empty or not present. */
      return s;
    try {
      // "//" just means we have an authority. Skip over it.
 */
   * delimiter) or rootless (starts with a path segment). For example, <code>tel:+1-206-555-1212
      if (c == ':') {
   * rootless paths. <code>mailto:%2Fdev%2Fnull@example.com</code> is also rootless because its
      i++; // Skip '?'
  }

     */
    }
      }
      return this;
     * segments contain literal '/' characters, call {@link #setRawPath(String)} instead.

 * <p>Some URI components, e.g. scheme, are required while others may or may not be present, e.g.
     * Set the "user info" component of the new URI, e.g. "username:password", not including the
     *
    CharsetEncoder encoder =
 *   <li><code>tel:+1-206-555-1212</code>

      }
 * detected early. {@link java.net.URI#create(String)} is similarly strict, which makes migration
      if (userInfoEnd >= 0) {
    if (hasAuthority()) {
 *   <li>Does not support "IPvFuture" literal addresses.
import java.util.List;
   * Returns the path component of this URI in its originally parsed, possibly percent-encoded form.
    /**
 * when the authority is the empty string, e.g.<code>file:///path</code>. {@link Uri}'s getters
   * form, without any leading '?' character.
    return percentDecodeAssumedUtf8(path);
   *
    }

   * {@inheritDoc}
  @Nullable
    Builder setRawFragment(String fragment) {
      char c = s.charAt(i);
    }
 *
      return this;
  @Nullable
 * by RFC 2732.
      this.path = prototype.path;
    int i = 0;
     * <p>The port can be any non-negative integer. A negative value represents "no port".
    private String path = "";

  /**
      builder.setRawQuery(s.substring(queryStart, i));
   * @throws IllegalArgumentException if 's' contains characters out of range or invalid percent
  @Nullable private final String query;
  /**
   */
      String path, ImmutableList.Builder<String> out) {
  static final BitSet pChars =
    Builder setRawScheme(String scheme) {
   * Returns true iff this URI's path component starts with the '/' segment delimiter (rather than a
  /** Returns the raw port component of this URI in its originally parsed form. */
     * <p>The fragment can contain any string of codepoints. Codepoints that can't be encoded
      this.host = host;
        && Objects.equals(userInfo, other.userInfo)
  /**
    for (int i = start; i < path.length(); ) {
    return null;

        break;
     *
   * Returns the percent-decoded "User Information" component of this URI, or null if not present.
 * <h2>Migrating from RFC 2396 and {@link java.net.URI}</h2>
   * #getRawQuery()}, {@link #percentDecode(CharSequence)}, then decode the bytes for themselves.

  // userinfo      = *( unreserved / pct-encoded / sub-delims / ":" )
  static final BitSet unreservedChars =

      } else {
  static final BitSet reservedChars = BitSet.valueOf(new long[] {0xac009fda00000000L, 0x28000001L});
      // method of InetAddresses because it doesn't try to match interfaces on the local machine.

  public static Uri parse(String s) throws URISyntaxException {
   *
          String scope = host.substring(percentIndex, host.length() - 1);
  /**
      return this;
      this.userInfo = prototype.userInfo;
   *
        throw new IllegalArgumentException("No authority -- Path cannot start with '//'");
   *
  }
     * Specifies the "port" component of the new URI, e.g. "8080".
    // 3.5. Fragment, if we stopped at '#'.
   * <p>Decoding errors are indicated by a {@code '\u005CuFFFD'} unicode replacement character in
 * this distinction too, *except* when it comes to the authority and host components: {@link
     *

   * returned list. For example, <code>file://localhost/foo/bar/</code> has path segments <code>
   *
 * It isn't quite general-purpose. It definitely would not be suitable for building an HTTP user
      for (int i = 0; i < scheme.length(); i++) {
    // 3.2. Authority. Look for '//' then keep scanning until '/', '?', or '#'.
 * Unless required by applicable law or agreed to in writing, software
  }
      for (; i < n; ++i) {
    private String fragment;
 * this class has only getters for those components but no {@link
     * Specifies the query component of the new URI (not including the leading '?').
     * <p>The registered name can contain any string of codepoints. Codepoints that can't be encoded
   * although RFC 3986 doesn't specify an encoding.
      checkArgument(path != null, "Path can be empty but not null");
  public boolean isPathAbsolute() {
   * themselves.
 *
    return outBuf;
  @Nullable
   * #getRawHost()}, {@link #percentDecode(CharSequence)}, then decode the bytes for themselves.
    public Builder setPort(int port) {
  // Components are stored percent-encoded, just as originally parsed for transparent parse/toString
    return scheme;

   * <p>Two instances of {@link Uri} are equal if and only if they have the same string
 *
   * Returns this URI's path as a list of path segments not including the '/' segment delimiters.
    // RFC 3986 says a trailing slash creates a final empty segment.

    @CanIgnoreReturnValue
      // (The validity of a URI should be the same no matter which machine does the parsing.)
 *
 *
   * Returns the percent-decoded "query" component of this URI, or null if not present.
    this.scheme = checkNotNull(builder.scheme, "scheme");

   */
     * <p>This field is optional.
   * segment.
   */
 * <code>mailto:me@example.com?subject=foo</code> now has a query component whereas RFC 2396
   */
      } else {
  }
 *   <li>Path doesn't have to start with a slash. For example, the path of <code>
   * the output. Callers who want to detect and handle errors in some other way should call {@link
    return percentDecodeAssumedUtf8(getRawAuthority());
  // See UriTest for how these were computed from the ABNF constants in RFC 3986.
        }
    // 3.4. Query, if we stopped at '?'.
      }
   */
 * <h2>Examples</h2>
  /**
     *
      int userInfoEnd = authority.indexOf('@');
    this.path = builder.path;
import java.net.InetAddress;
   *
      }
 * class implements RFC 6874 anyway, mostly to avoid creating a barrier to migration away from
 *   <li><code>http://admin@example.com:8080/controlpanel?filter=users#settings</code>
 * opaque mode when it sees one. {@link Uri} does allow underscores in host, to accommodate
   * #getRawPath()}, {@link #percentDecode(CharSequence)}, then decode the bytes for themselves.
    for (; i < n; ++i) {
     * @param query the new query component, or null to clear this field
  public boolean isPathRootless() {
    return new Builder(this);
      if (scheme.isEmpty() || !alphaChars.get(scheme.charAt(0))) {
        if (h1 == -1 || h2 == -1) {
      this.port = port;
      this.path = path;
   * <p>A leading '/' delimiter cannot be detected using this method. For example, both <code>

        sb.append(hexDigitsByVal[b & 0x0F]);
    private String userInfo;
        if (outBuf != null) {
      if (c == '%') {
      int authorityStart = i;
   * java.net.URI}.
    return scheme != null && fragment == null;
      } else {
    return -1;
      this.query = prototype.query;
   * an encoding.
 * note some differences.
  }
              "Invalid hex digit in " + what + " at index " + i + " of: " + s);
        sb.append(hexDigitsByVal[(b & 0xF0) >> 4]);
      i += 2;
      int b = 0xff & utf8Bytes.get();
     * @return this, for fluent building
    } catch (CharacterCodingException e) {
     * Sets the scheme, e.g. "https", "dns" or "xds".

  }
    for (; i < n; ++i) {
      char c = s.charAt(i);

      throw new IllegalArgumentException("Missing required scheme.");
        // Must be a "registered name".
  }
    sb.append(scheme).append(':');
     * @param port the new "port" component, or -1 to clear this field
   * </code>, <code>mailto:me@example.com</code> and <code>urn:isbn:978-1492082798</code> all have
        && Objects.equals(query, other.query)
  }
   *
   * java.net.URI}.
   * <p>This method assumes the host was encoded as UTF-8, as mandated by RFC 3986.
  @Override
      // 3.2.1. UserInfo. Easy, because '@' cannot appear unencoded inside userinfo or host.

   * the output. Callers who want to detect and handle errors in some other way should call {@link
      if (c == ']') {
 * <p>Those migrating from {@link java.net.URI} and/or its primary specification in RFC 2396 should
 *   <li>Can only represent a URI, not a "URI-reference" or "relative reference". In other words, a
      BitSet.valueOf(new long[] {0x2fff7fd200000000L, 0x47fffffe87ffffffL});
 *   <li><code>dns://8.8.8.8/storage.googleapis.com</code>
   * returned string will match that original input exactly.
  /** Returns a new Builder initialized with the fields of this URI. */
     *
        throw new IllegalArgumentException("Has authority -- Non-empty path must start with '/'");
  }
        // Found a non-digit, non-colon, non-bracket.
      return this;
   * #getRawFragment()}, {@link #percentDecode(CharSequence)}, then decode the bytes for themselves.
 *
   */
      if (nextSlash >= 0) {
    }
     *
  @Nullable
  }

  public String getHost() {

   * <p>If this URI was created by {@link #parse(String)} or {@link #create(String)}, then the
      this.path = percentEncode(path, pCharsAndSlash);
    }
      return this;
    percentDecode(s, "input", null, outBuf);
    Builder builder = new Builder();
      for (; i < n; ++i) {
  /**
import com.google.common.net.InetAddresses;
    for (int i = authority.length() - 1; i >= hostStart; --i) {
   * <p>Prefer this method over {@link #getPath()} because it preserves the distinction between
 *
     */
  static final BitSet alphaChars = BitSet.valueOf(new long[] {0L, 0x7fffffe07fffffeL});
          Integer.parseInt(port); // Result unused.
   * ["foo", "bar", ""]</code>
   */
     * literally will be percent-encoded for you.
  public List<String> getPathSegments() {
  static final BitSet genDelimsChars =
   * http://some-host/foo/bar.txt</code>) will experience false negatives.
    return sb.toString();
  @Nullable
    }
      return this;
        i = path.length();
  static final BitSet queryChars =
    return port != null && !port.isEmpty() ? Integer.parseInt(port) : -1;
/*
  @Nullable
    StringBuilder sb = new StringBuilder();
      throw new IllegalArgumentException("Malformed input", e); // Must be a broken surrogate pair.
 *
   *
  }
 *   <li>Does not support different character encodings. Assumes UTF-8 in several places.
      BitSet.valueOf(new long[] {0x2fffffd200000000L, 0x47fffffe87ffffffL});
    public Builder setUserInfo(@Nullable String userInfo) {
     * <p>User info can contain any string of codepoints. Codepoints that can't be encoded literally
   * <p>NB: This method *assumes* this component was encoded as UTF-8, although RFC 3986 doesn't
   *   <li>file:///home%2Ffolder/my%20file
 *
   * Returns the "User Information" component of this URI in its originally parsed, possibly

   * segment delimiter).
          break;

 * <h3>Uniform Authority Syntax</h3>
  /** Returns the scheme of this URI. */
  }
      if (!InetAddresses.isUriInetAddress(host)) {
    // https://datatracker.ietf.org/doc/html/rfc3986#section-5.3
 * <p>The RFC 3986 definition of path is now more liberal to accommodate this:
  /**
   * representation, which RFC 3986 calls "Simple String Comparison" (6.2.1). Callers with a higher

   * equivalent to {@code getFragment() == null}. It mostly exists for compatibility with {@link
    @CanIgnoreReturnValue
    }
      return sb.toString();
    ImmutableList.Builder<String> segmentsBuilder = ImmutableList.builder();
     * <p>See <a href="https://datatracker.ietf.org/doc/html/rfc3986#section-3.3">RFC 3986 3.3</a>
     *

 *   <li><code>file:///My%20Computer/Documents/letter.doc</code>
     * Specifies the new URI's path component as a string of zero or more '/' delimited segments.
   *
        checkPercentEncodedArg(segment, "path segment", pChars);
     *
 * easy, except for the server/registry-based ambiguity addressed by {@link
  }
      }
   * <p>All instances of {@link Uri} are RFC 3986 URIs, not "relative references", so this method is
     *
 *
 *   <li>Has no knowledge of the particulars of any scheme, with respect to normalization and
import java.util.Locale;

   * <p>NB: This method assumes the query was encoded as UTF-8, although RFC 3986 doesn't specify an
    }
     *

 * service, or some other abstract entity.
     *
 *       file://localhost</code>, or that <code>joe@example.com</code> is the same as <code>
  public String getRawPort() {
 *
      this.fragment = prototype.fragment;
import java.nio.charset.CodingErrorAction;
}
      builder.setRawFragment(s.substring(i));
    }

 * <h3>Other Specific Differences</h3>
      char c = s.charAt(i);
     * for more.
 *
      this.host = regName;
     * <p>Query can contain any string of codepoints. Codepoints that can't be encoded literally
      sb.append(':').append(port);
  public String getRawHost() {
  static final BitSet schemeChars =
     *
      this.port = prototype.port;
  // round-tripping.
 * registries other than DNS. So <code>http://my_site.com:8080/index.html</code> now parses as a
      if (host == null) {
   * <p>A trailing '/' delimiter in the path results in the empty string as the last element in the
 * (getter returns null) and one with an empty value (getter returns ""). {@link java.net.URI} makes
   *
    }
    }
 * authority. {@link Uri} is careful to preserve the distinction between an absent string component
    for (int i = 0; i < s.length(); i++) {
    int schemeColon = -1;
  private static void parseAssumedUtf8PathIntoSegments(
   *   <li>file:///home/folder/my%20file
      this.port = port < 0 ? null : Integer.toString(port);
  public String getRawFragment() {

      }
    if (fragment != null) {
   * the output. Callers who want to detect and handle errors in some other way should call {@link
    @CanIgnoreReturnValue
     * <p>See <a href="https://datatracker.ietf.org/doc/html/rfc3986#section-3.3">RFC 3986 3.3</a>
        }
    private String port;
  static final BitSet userInfoChars =
        return i;
  // reserved      = gen-delims / sub-delims
  public String getScheme() {
   *
    }
          .decode(utf8Bytes)
      }
      String scope = inetAddrStr.substring(percentIndex, inetAddrStr.length() - 1);
    }

 * java.net.URI#getAuthority()} and {@link java.net.URI#getHost()} return null when an authority is
    }
   * distinguish these cases.
 *
   * <p>Contrast rootless paths with absolute ones (see {@link #isPathAbsolute()}.
   */
     * @return this, for fluent building
   *
  private static int findPortStartColon(String authority, int hostStart) {
   */
     *
      this.query = percentEncode(query, queryChars);
/**
   *
    // Checks common to the parse() and Builder code paths.
      sb.append('?').append(query);
    try {
 * <p>RFC 2396 does not allow underscores in a host name, meaning {@link java.net.URI} switches to
        break;
        break;
      checkPercentEncodedArg(userInfo, "userInfo", userInfoChars);
        regName = regName.toLowerCase(Locale.ROOT);
     *
      this.userInfo = userInfo;
 * appropriate for parsing user input or web content, but this class is meant for gRPC clients,
      if (percentIndex < 0) {
 *   <li><code>mailto:John.Doe@example.com</code>
    return port;
   * #getRawAuthority()}, {@link #percentDecode(CharSequence)}, then decode the bytes for
    while (utf8Bytes.hasRemaining()) {
@Internal
     * <p>Path segments can consist of any string of codepoints but the caller must first percent-
     * will be percent-encoded for you as UTF-8.
    if (host != null) {
     * segments contain literal '/' characters, you must percent-encode them.
   * @throws URISyntaxException if 's' is not a valid RFC 3986 URI.
  /**
  public int getPort() {
   * A literal % character must be encoded as %25.
    @CanIgnoreReturnValue
  // Checks a raw path for validity and parses it into segments. Let 'out' be null to just validate.
  @Override

   * delimiter) or rootless (starts with a path segment). For example, <code>file:///resume.txt
    if (s == null || s.indexOf('%') == -1) {
  /**
        builder.setRawHost(authority.substring(hostStart, authority.length()));
import java.nio.charset.CharsetEncoder;
   * encoding.
     *
    final int n = s.length();

    @CanIgnoreReturnValue
    return !path.isEmpty() && !path.startsWith("/");
    return percentDecodeAssumedUtf8(host);
import java.nio.charset.StandardCharsets;
      throw new VerifyException(e); // Should not happen when encoding to UTF-8.
   * <p>Each percent-encoded sequence (e.g. "%F0" or "%2a", as defined by RFC 3986 2.1) is decoded
  }
    return Objects.hash(scheme, userInfo, host, port, path, query, fragment);
    } catch (IllegalArgumentException e) {
    return path;
  private static String percentDecodeAssumedUtf8(@Nullable String s) {
     * <p>This method interprets all '/' characters in 'path' as segment delimiters. If any of your
    }
  @Nullable

  static final BitSet regNameChars =
  public String getRawUserInfo() {
      this.host = prototype.host;
   * #getRawUserInfo()}, {@link #percentDecode(CharSequence)}, then decode the bytes for themselves.
    int pathStart = i;
    Builder setRawHost(String host) {
   */
        try {
  private static void checkPercentEncodedArg(String s, String what, BitSet allowedChars) {
   * Returns the query component of this URI in its originally parsed, possibly percent-encoded
          throw new IllegalArgumentException("Invalid port", e);
      if (host.startsWith("[") && host.endsWith("]")) {
  }
      this.fragment = percentEncode(fragment, fragmentChars);
        schemeColon = i;
      if (out != null) {
     * @return this, for fluent building
import java.util.BitSet;
      this.scheme = scheme;
   * {@inheritDoc}
  /** Builder for {@link Uri}. */
    }

     *
      }
   *
    builder.setRawScheme(s.substring(0, schemeColon));
      }
  /**
  /**
      throw new URISyntaxException(s, e.getMessage());
        char c = scheme.charAt(i);
  /**
   *     encoding sequences.
    builder.setRawPath(s.substring(pathStart, i));
   */
   *
 *   <li><code>urn:isbn:978-1492082798</code>
   * </code>, <code>file:/resume.txt</code> and <code>file://localhost/</code> all have absolute
import com.google.errorprone.annotations.CanIgnoreReturnValue;
    }
 * whereas RFC 2396 considered everything after the scheme to be opaque.
      BitSet.valueOf(new long[] {0x2bff7fd200000000L, 0x47fffffe87fffffeL});
      }
      if (regName != null) {
    }
 * <ul>
    this.userInfo = builder.userInfo;

            .onMalformedInput(CodingErrorAction.REPORT)
      } else if (allowedChars == null || allowedChars.get(c)) {
    public Builder setHost(@Nullable String regName) {
    public Builder setPath(String path) {
    }
        }

  /**
    private String scheme;
    this.fragment = builder.fragment;
      sb.append(userInfo).append('@');
 * <p>This class aims to meet the needs of grpc-java itself and RPC related code that depend on it.
     * literally will be percent-encoded for you as UTF-8.
     * Specifies the "host" component of the new URI in its "registered name" form (usually DNS),
    // Returned list must be immutable but we intentionally keep guava out of the public API.
      sb.append('#').append(fragment);

        sb.append((char) b);

      }
     * <p>This field is required but can be empty (its default value).

     *
        segment = path.substring(i, nextSlash);
    }
  static final BitSet subDelimsChars = BitSet.valueOf(new long[] {0x28001fd200000000L});
