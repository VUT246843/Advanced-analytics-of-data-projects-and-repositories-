
            IllegalStateException.class,
    assertThat(uri.toString()).isEqualTo("scheme://authority/path#fragment");
    // We expect the scope ID to be percent encoded.
    return bitset;
            .setFragment(null)
    assertThat(uri.getRawHost()).isEqualTo("[2001:db8::7]");
  }

  }

    assertThat(uri.getScheme()).isEqualTo("scheme");
  @Test
    assertThat(uri.toString()).isEqualTo("s://a%20b/p%20ath?q%20uery#f%20ragment");
  public void builder_noHost_hasPort_throws() {
    assertThat(uri.getPathSegments()).containsExactly("www.example.com");
  public void parse_emptyUserInfo() {
  @Test

        Uri.newBuilder()
        assertThrows(URISyntaxException.class, () -> Uri.parse("1scheme://authority/path"));
                Inet6Address.getByAddress(null, InetAddresses.forString("fe80::1").getAddress(), 1))
    for (char c : chars) {
    assertThat(uri.toString()).isEqualTo("scheme:/path?query#fragment");
    URISyntaxException e = assertThrows(URISyntaxException.class, () -> Uri.parse("s://a/p%2"));
    assertThat(uri.toString()).isEqualTo("s://a/%E2%82%AC");
    assertThat(uri.getPath()).isEqualTo("/path");

    assertThat(uri.getPort()).isEqualTo(1234);
    e = assertThrows(URISyntaxException.class, () -> Uri.parse(":path"));
    Uri uri = Uri.newBuilder().setScheme("http").setHost(address).build();
  private static BitSet bitSetOfRange(char from, char to) {
  public void parse_noAuthority() throws URISyntaxException {
  public void parse_onePathSegment_rootless() throws URISyntaxException {
  public void serializedCharacterClasses_matchComputed() {

  }
    assertThat(uri.getRawAuthority()).isEqualTo("user%2Ename:pass%2Eword@a%2db:1234");
    assertThat(uri.getRawPath()).isEqualTo("/%4a%4B%2f%2F");
 * Copyright 2025 The gRPC Authors
    Uri uri =
            .build();
    assertThat(uri.getHost()).isEqualTo("[fe80::1%1]");
        assertThrows(IllegalStateException.class, () -> Uri.newBuilder().build());
    Uri uri =
    assertThat(uri.getPort()).isLessThan(0);
}
        .addEqualityGroup(Uri.create("scheme:path"))
  }
  @Test
  public void parse_unTerminatedAuthority_throws() {
 *
  }
    IllegalArgumentException e =
 * limitations under the License.
    // Unnecessary and mixed case percent encodings.
            .setQuery("fGh")
    URISyntaxException e = assertThrows(URISyntaxException.class, () -> Uri.parse("foo:bär"));
import static org.junit.Assert.assertThrows;
  public void parse_invalidScheme_throws() {
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test
    assertThat(Uri.create("scheme://authority/path?query#fragment").isAbsolute()).isFalse();




  }
        assertThrows(URISyntaxException.class, () -> Uri.parse("http://other.com\\@intended.com"));
  public void parse_emptyPort() {
            .setHost("a[]")
  }
            .setScheme("scheme")
import static org.junit.Assume.assumeNoException;
    assertThat(uri.getPath()).isEqualTo("/path");
    assertThat(uri.getScheme()).isEqualTo("scheme");
    assertThat(uri.getPathSegments()).containsExactly("JK//");
  @Test
    assertThat(Uri.userInfoChars)
    assertThat(Uri.reservedChars).isEqualTo(or(Uri.genDelimsChars, Uri.subDelimsChars));

 * Unless required by applicable law or agreed to in writing, software
    URISyntaxException e =
    Uri uri = Uri.create("scheme:/");
    assertThat(uri.getRawPort()).isEqualTo("080"); // Leading zeros.
    assertThat(uri.toString()).isEqualTo("s://a/emojis/%F0%9F%98%8A/icon.png");
    // We expect the scope ID to be percent encoded.

    assertThat(uri.getQuery()).isNull();
    e = assertThrows(URISyntaxException.class, () -> Uri.parse("s://a/p%2G"));
  public void builder_percentEncodingLoneHighSurrogate_throws() {
    assertThat(uri.getFragment()).isEqualTo("fragment");
            () -> Uri.newBuilder().setScheme("s").setPath("//path").build());
  @Test
    assertThat(uri.isPathRootless()).isTrue();
  }
 * you may not use this file except in compliance with the License.
  public void parse_emptyFragment() {
    assertThat(Uri.digitChars).isEqualTo(bitSetOfRange('0', '9'));
            .setScheme("s")
  public void toString_percentEncoding() throws URISyntaxException {
  public void parse_invalidCharactersInFragment_throws() {
    assertThat(uri.getHost()).isEqualTo("[fe80::1%eth0]");


  @Test
  @Test
  }
    assertThat(uri.getHost()).isEqualTo("[::1%lo]");
    assertThat(e.getMessage()).contains("Cannot set userInfo without host");

    URISyntaxException e = assertThrows(URISyntaxException.class, () -> Uri.parse("scheme/"));
    Uri uri =


  public void toString_percentEncodingLiteralPercent() throws URISyntaxException {
  }
    return bitset;
    assertThat(uri.isPathRootless()).isFalse();
    assertThat(uri.getHost()).isEqualTo("[fe80::1%foo-bar/blah]");
  public void builder_numericPort() throws URISyntaxException {
    assertThat(uri.getPath()).isEqualTo("/p%20ath");
    assertThat(uri.isPathRootless()).isTrue();
  @Test
  public void parse_emptyAuthority() {
            .build();
    Uri uri = Uri.create("s://auth/");
    assertThat(uri.getScheme()).isEqualTo("scheme");
        .addEqualityGroup(Uri.create("scheme:/path?query"))

    assertThat(e.getMessage()).contains("Missing required scheme");
  public void parse_unTerminatedScheme_throws() {
  public void parse_invalidCharactersInScheme_throws() {
    assertThat(e).hasMessageThat().contains("Invalid character in host");
    assertThat(uri.getQuery()).isEqualTo("query");
    assertThat(uri.getPort()).isEqualTo(80);

        .isEqualTo(or(Uri.unreservedChars, Uri.subDelimsChars, bitSetOf(':')));
    assertThat(uri.getFragment()).isEqualTo("fragment");

    assertThat(Uri.create("scheme://authority/path?query").isAbsolute()).isTrue();
  }
  public void builder_noScheme_throws() {
    assertThat(uri.toString()).isEqualTo("scheme://[2001:4860:4860::8844]");
    assertThat(uri.getRawHost()).isEqualTo("[fe80::1%25foo%2Dbar%2Fblah]");
    assertThat(uri.toString()).isEqualTo("scheme://authority/path?query");

  public void parse_allComponents() throws URISyntaxException {
    BitSet bitset = new BitSet();

        assertThrows(URISyntaxException.class, () -> Uri.parse("http://other.com\\.intended.com"));
    assertThat(uri.getAuthority()).isEqualTo("user@host:0443");
    assertThat(uri.getAuthority()).isEqualTo("user.name:pass.word@a-b:1234");
    Uri uri = Uri.create("scheme:#");
    URISyntaxException e = assertThrows(URISyntaxException.class, () -> Uri.parse("foo:#bär"));
    try {
  @Test
    assertThat(e).hasMessageThat().contains("Invalid character in path");
  @Test
    assertThat(e).hasMessageThat().contains("Invalid character in userInfo");
public final class UriTest {
    assertThat(e).hasMessageThat().contains("Missing required scheme");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void builder_ipv6Literal() throws URISyntaxException {
    Uri uri = Uri.parse("scheme://authority/path#fragment");
    assertThat(uri.isAbsolute()).isTrue();
  }
    // IPv6 host has non-canonical :: zeros and mixed case hex digits.
    assertThat(uri.getPort()).isEqualTo(12345);
            IllegalStateException.class,

  @Test
  }
import java.util.BitSet;
        assertThrows(
  @Test
    uri = Uri.create("s://auth#");
        Uri.newBuilder()

  @Test

            .setScheme("http")
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(e.getMessage()).contains("Non-empty path must start with '/'");

    assertThat(Uri.create("scheme://authority/path").isAbsolute()).isTrue();
    assertThat(e).hasMessageThat().contains("Invalid character in host");

  public void parse_invalidCharactersInPath_throws() {
            .setHost("a")
    Uri uri = Uri.create("file:/foo");
    assertThat(uri.getFragment()).isNull();
  @Test
  public void parse_twoPathSegments() throws URISyntaxException {
    assertThat(uri.getRawPort()).isEqualTo("012345");
            .setHost(InetAddresses.forString("2001:4860:4860::8844"))
        assertThrows(
  @Test
  }
            .setScheme("s")
    Uri uri = Uri.parse("http://[fe80::1%25foo-bar%2Fblah]");
    assertThat(uri.toString()).isEqualTo("scheme://user@host:0443/path?query#fragment");
  public void parse_twoPathSegments_rootless() throws URISyntaxException {
    assertThat(uri.getAuthority()).isEmpty();
    Uri uri = Uri.create("scheme:?");
            .build();
  public void builder_normalizesIpv6Literal() {
        assertThrows(URISyntaxException.class, () -> Uri.parse("scheme://user@host/p?q[]uery"));
  public void parse_invalidCharactersInQuery_throws() {
            .setQuery("q uery")
            IllegalArgumentException.class,
  @Test
    assertThat(uri.isAbsolute()).isFalse(); // Has a fragment.


    assertThat(e).hasMessageThat().contains("Scheme must start with an alphabetic char");
    Uri uri = Uri.newBuilder().setScheme("s").setHost("a").setPath("/€").build();
    assertThat(uri.getAuthority()).isEqualTo("auth");
  @Test
            .setScheme("s")
    URISyntaxException e =
  }
    assertThat(uri.getRawPort()).isEqualTo("0443");
  @Test
    assertThat(uri.getAuthority()).isEqualTo("[2001:db8::7]");
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(uri.getRawFragment()).isEqualTo("f%20ragment");
        .addEqualityGroup(Uri.create("scheme:/path"))
    Uri uri = Uri.parse("scheme:/path?query#fragment");
  @Test
 */
    assertThat(uri.getRawPort()).isNull();
  @Test
  }
            .setHost("a b")
        .addEqualityGroup(



    assertThat(uri.toString()).isEqualTo("s://a/p%2520ath?q%25uery#f%25ragment");
    assertThat(uri.getUserInfo()).isEqualTo("user");

  }
    for (BitSet bs : bitsets) {
            () -> Uri.newBuilder().setPath("\uD83D")); // Lone high surrogate.
  public void parse_invalidPercentEncoding_throws() {
  }

    }
    assertThat(uri.getHost()).isEqualTo("[2001:db8::7]");
        assertThrows(URISyntaxException.class, () -> Uri.parse("scheme://h ost/path"));
  }
    BitSet bitset = new BitSet();
    assertThat(uri.getFragment()).isEqualTo("f%ragment");
  public void parse_invalidBackslashScope_throws() {
    assertThat(uri.getFragment()).isEmpty();

  @Test
    URISyntaxException e =
import static com.google.common.truth.Truth.assertThat;
    assertThat(uri.getAuthority()).isEqualTo("[2001:db8::7]:012345");
  public void builder_ipv6ScopedLiteral_named() throws UnknownHostException {
    assertThat(uri.getPathSegments()).isEmpty();
    assertThat(Uri.regNameChars).isEqualTo(or(Uri.unreservedChars, Uri.subDelimsChars));
    for (char c = from; c <= to; c++) {
  @Test
            .setHost("a")
    assertThat(uri.getAuthority()).isEqualTo("authority");
            .setHost((String) null)
    assertThat(uri.getPath()).isEqualTo("/p ath");
    IllegalStateException e =
    assertThat(uri.getRawQuery()).isEqualTo("q%20uery");
    assertThat(uri.getHost()).isEmpty();
  @Test
  @Test
  @Test
            IllegalArgumentException.class,
    assertThat(uri.getQuery()).isEqualTo("LM");
    assertThat(uri.getQuery()).isNull();
  }
    assertThat(uri.getScheme()).isEqualTo("scheme");
      assumeNoException(e);
  }
  }
            .setQuery("q%uery")
            .setHost(
  }
        .addEqualityGroup(Uri.create("scheme://authority/path"))

            .setFragment("f ragment")
  @Test
    Uri uri = Uri.create("scheme:");
  }
    assertThat(uri.getPath()).isEqualTo("/€");
  @Test
  public void parse_rootless() throws URISyntaxException {

    URISyntaxException e =

    assertThat(uri.toString()).isEqualTo("scheme://[abcd::efab]");
    assertThat(uri.getAuthority()).isEqualTo("host:");
@RunWith(JUnit4.class)
  }
  @Test
  public void parse_pathSegments_empty() throws URISyntaxException {
  @Test
  public void builder_ipv6PercentEncodedScopedLiteral() {
    Uri uri = Uri.create("http://[2001:dB8::7]:080/%4a%4B%2f%2F?%4c%4D#%4e%4F").toBuilder().build();
  }
    assertThat(uri.getQuery()).isEqualTo("q uery");

    assertThat(e.getMessage()).contains("Path cannot start with '//'");
        Uri.newBuilder()

    assertThat(uri.getPath()).isEqualTo("ceo@company.com");
            .setScheme("s")

    assertThat(uri.getRawHost()).isEqualTo("aB%4A%4b");
  }
  }
    }
      bitset.set(c);

  @Test
  public void builder_canClearAllOptionalFields() {
import com.google.common.testing.EqualsTester;

  @Test
    // Unfortunately, there's no Java API to create an Inet6Address with an arbitrary interface-
        assertThrows(URISyntaxException.class, () -> Uri.parse("scheme://user@host/path#f[]rag"));
    assertThat(uri.getRawPort()).isEqualTo("");

  public void parse_transparentRoundTrip_regName() {
  public void parse_emptyPath() throws URISyntaxException {
            .setFragment("f/?")
    assertThat(uri.getRawHost()).isEqualTo("[2001:dB8::7]");
  @Test
    assertThat(Uri.unreservedChars)
    Uri uri = Uri.parse("scheme:");
  }
  }
    assertThat(uri.getAuthority()).isEqualTo("authority");

      return; // Not reached.
    Uri uri = Uri.create("scheme://@host");
  }
  @Test
    assertThat(uri.toString()).isEqualTo("http://[2001:dB8::7]:080/%4a%4B%2f%2F?%4c%4D#%4e%4F");
  private static BitSet or(BitSet... bitsets) {
    assertThat(uri.getQuery()).isNull();

    assertThat(uri.isPathAbsolute()).isTrue();

    assertThat(e).hasMessageThat().contains("Invalid character in query");

            .setFragment("IjK")
    assertThat(e).hasMessageThat().contains("Scheme must start with an alphabetic char");
    assertThat(uri.getFragment()).isNull();
import com.google.common.net.InetAddresses;
    Uri uri = Uri.create("file:/foo/");
  }
    Uri uri = Uri.create("file:///foo/bar");

    Uri uri = Uri.parse("http://[fe80::1%25eth0]");
  @Test
    assertThat(uri.getAuthority()).isEqualTo("auth");
    assertThat(uri.getScheme()).isEqualTo("mailto");
  }
        .isEqualTo(bitSetOf('!', '$', '&', '\'', '(', ')', '*', '+', ',', ';', '='));
    assertThat(e).hasMessageThat().contains("Invalid character in scope");
    assertThat(uri.toString()).isEqualTo("http://abc/CdE?fGh#IjK");
            .setQuery("q/?")
    assertThat(Uri.queryChars).isEqualTo(or(Uri.pChars, bitSetOf('/', '?')));
  }
  public void parse_noQuery() throws URISyntaxException {
  public void parse_invalidBackslashInHost_throws() {
    assertThat(uri.getRawHost()).isEqualTo("[fe80::1%25eth0]");
    BitSet bitset = new BitSet();
        .isEqualTo(or(Uri.digitChars, Uri.alphaChars, bitSetOf('+', '-', '.')));
  public void builder_percentEncodingNonAscii() throws URISyntaxException {
  public void parse_transparentRoundTrip_ipLiteral() {
    assertThat(e).hasMessageThat().contains("Invalid character in fragment");

            Uri.create("scheme://authority/path?query#fragment"),

    assertThat(uri.getHost()).isEqualTo("host");
    assertThat(uri.toString()).isEqualTo("scheme://host:");
  public void parse_emptyQuery() {
  public void parse_decodingPercent() throws URISyntaxException {

import java.net.UnknownHostException;
            .setPath("/emojis/😊/icon.png") // Smile requires two chars to express in a java String.
            .build();
  }
    assertThat(uri.getRawHost()).isEqualTo("a%2db");
    assertThat(uri.toString()).isEqualTo("scheme://authority");
  }
    assertThat(uri.getFragment()).isEqualTo("fragment");
    assertThat(uri.toString()).isEqualTo("scheme://@host");
        .isEqualTo(or(Uri.alphaChars, Uri.digitChars, bitSetOf('-', '.', '_', '~')));
        .addEqualityGroup(Uri.create("scheme:path?query"))
            .setPort(-1)
  }
  public void parse_onePathSegment() throws URISyntaxException {
        assertThrows(
  @Test
    assertThat(uri.toString()).isEqualTo("http://aB%4A%4b:080/%4a%4B%2f%2F?%4c%4D#%4e%4F");
  }
    assertThat(uri.getRawPath()).isEqualTo("/%4a%4B%2f%2F");
    e = assertThrows(URISyntaxException.class, () -> Uri.parse("scheme?"));
  @Test

  public void builder_normalizesCaseWhereAppropriate() {
    assertThat(e.getMessage()).contains("Malformed input");
            () -> Uri.newBuilder().setScheme("scheme").setUserInfo("user").build());
  public void builder_noAuthority_pathStartsWithDoubleSlash_throws() throws URISyntaxException {

    URISyntaxException e =
  @Test
  @Test
  public void parse_ipv6Literal_withPort() throws URISyntaxException {
  public void isAbsolute() {
            () -> Uri.newBuilder().setScheme("s").setHost("a").setPath("path").build());
    Uri uri = Uri.parse("scheme://authority");
  public void parse_decoding() throws URISyntaxException {
  }

        .addEqualityGroup(Uri.create("scheme:/path#fragment"))
    assertThat(uri.getFragment()).isEqualTo("f ragment");
    assertThat(uri.getRawPort()).isEqualTo("080"); // Leading zeros.
            .build();
 *

    assertThat(uri.getScheme()).isEqualTo("scheme");
        .addEqualityGroup(Uri.create("scheme://authority/path?query"))
  @Test
    assertThat(uri.getPathSegments()).containsExactly("");
      bitset.or(bs);
  public void parse_emptyPathWithAuthority() throws URISyntaxException {
    assertThat(uri.toString()).isEqualTo("scheme://host:80");
    // Unnecessary and mixed case percent encodings.
    Uri uri = Uri.parse("s://a/p%2520ath?q%25uery#f%25ragment");
  public void builder_noHost_hasUserInfo_throws() {
  public void parse_ipv6ScopedLiteral() throws URISyntaxException {
  }
            .setFragment("f%ragment")
    assertThat(uri.getPath()).isEqualTo("/foo/bar");
    Uri uri =
  }
 *
    assertThat(uri.getPort()).isEqualTo(80);
    assertThat(uri.isPathAbsolute()).isFalse();
  public void toString_percentEncodingMultiChar() throws URISyntaxException {
  }
  }

    Uri uri = Uri.create("file:/foo/bar");

    assertThat(uri.getQuery()).isEmpty();
    assertThat(uri.getQuery()).isEqualTo("subject=raise");
    assertThat(uri.getFragment()).isNull();
/*
  @Test
import java.net.URISyntaxException;
  public void parse_nonAsciiCharacterInFragment_throws() throws URISyntaxException {
    assertThat(uri.getFragment()).isEqualTo("NO");
    assertThat(uri.toString()).isEqualTo("scheme:");

  public void builder_encodingWithAllowedReservedChars() throws URISyntaxException {
    Uri uri =
            .build();
  @Test
    assertThat(uri.getPathSegments()).containsExactly("JK//");
    assertThat(uri.getPort()).isEqualTo(443);
    assertThat(uri.getScheme()).isEqualTo("scheme");
    assertThat(e).hasMessageThat().contains("Invalid character");
    Uri uri = Uri.create("file:foo/bar");
  public void parse_invalidCharactersInHost_throws() {
            .build();
    assertThat(uri.getPath()).isEqualTo("/path");
    assertThat(uri.isPathAbsolute()).isFalse();
  @Test
  @Test
    assertThat(uri.getRawQuery()).isEqualTo("%4c%4D");
    assertThat(uri.toString()).isEqualTo("mailto:ceo@company.com?subject=raise");
  public void parse_decodingNonAscii() throws URISyntaxException {
        assertThrows(URISyntaxException.class, () -> Uri.parse("scheme://u ser@host/path"));
    assertThat(uri.toString()).isEqualTo("http:");
  }
            .setQuery(null)
    assertThat(e).hasMessageThat().contains("Invalid");
    Uri uri = Uri.parse("scheme://[2001:db8::7]");
  @Test
    assertThat(uri.getScheme()).isEqualTo("scheme");
  }
    IllegalArgumentException e =
        Uri.newBuilder().setScheme("scheme").setHost(InetAddresses.forString("ABCD::EFAB")).build();
  }
    assertThat(uri.getQuery()).isEqualTo("LM");
  public void parse_percentEncodedPathSegment_rootless() throws URISyntaxException {
    return bitset;
            .setPath("/p ath")
    Uri uri =
    assertThat(Uri.pCharsAndSlash).isEqualTo(or(Uri.pChars, bitSetOf('/')));
  }
  private static BitSet bitSetOf(char... chars) {
  @Test
    assertThat(Uri.create("scheme://authority/path#fragment").isAbsolute()).isFalse();
import org.junit.Test;
  @Test
    assertThat(uri.getAuthority()).isNull();
    IllegalStateException e =
  public void parse_pathSegments_root() throws URISyntaxException {
    assertThat(uri.getAuthority()).isEqualTo("authority");
    assertThat(uri.getPathSegments()).containsExactly("foo");
  }
    assertThat(uri.isAbsolute()).isTrue();
            .setHost("aBc") // #section-3.2.2 says producers (Builder) should normalize to lower.
    assertThat(Uri.subDelimsChars)
  public void parse_onePathSegment_trailingSlash() throws URISyntaxException {
    Uri uri = Uri.newBuilder().setScheme("http").setRawHost("[fe80::1%25foo%2Dbar%2Fblah]").build();
    URISyntaxException e =
  @Test
    assertThat(e).hasMessageThat().contains("Missing required scheme");
  }
  @Test
  @Test
        assertThrows(URISyntaxException.class, () -> Uri.parse("scheme://user@host:8 0/path"));
  }
  }
    assertThat(uri.getRawPath()).isEqualTo("/p%20ath");

    assertThat(uri.getAuthority()).isEqualTo("@host");
    Uri uri = Uri.create("dns:www.example.com");
    Uri uri = Uri.create("mailto:%2Fdev%2Fnull@example.com");
  }
        Uri.create("http://user@host:80/path?query#fragment").toBuilder()
    assertThat(uri.getRawHost()).isEqualTo("[fe80::1%251]");

    assertThat(uri.isPathAbsolute()).isFalse();
    Uri uri =
    Uri uri =

  @Test
  @Test
    assertThat(e).hasMessageThat().contains("Invalid");
    assertThat(uri.isAbsolute()).isFalse(); // Has a fragment.
    URISyntaxException e =
  @Test
    // at all! The following address/interface is likely to be present on Linux test runners.
  }
            IllegalArgumentException.class,

    assertThat(uri.getPathSegments()).containsExactly("foo", "bar");
    assertThat(uri.getPort()).isEqualTo(-1);
  }
  }
    Uri uri = Uri.create("http://aB%4A%4b:080/%4a%4B%2f%2F?%4c%4D#%4e%4F").toBuilder().build();
    assertThat(uri.getPath()).isEmpty();
    }
  @Test
    assertThat(uri.getPath()).isEqualTo("/path");
  }
            () -> Uri.newBuilder().setScheme("scheme").setPort(1234).build());
    Uri uri = Uri.parse("scheme://user@host:0443/path?query#fragment");
    Uri uri = Uri.create("scheme://host:");
    assertThat(uri.getQuery()).isEqualTo("query");
    // Mixed case literal chars and hex digits.
    e = assertThrows(URISyntaxException.class, () -> Uri.parse("scheme#"));
      bitset.set(c);
  @Test
    assertThat(e).hasMessageThat().contains("Missing required scheme");
    assertThat(uri.getAuthority()).isEqualTo("auth");
  }
    assertThat(uri.getUserInfo()).isNull();

            // Create an address with a numeric scope_id, which should always be valid.
            .setUserInfo(null)
 * You may obtain a copy of the License at
    assertThat(uri.isPathRootless()).isFalse();

    assertThat(uri.getRawFragment()).isEqualTo("%4e%4F");
  public void parse_noFragment() throws URISyntaxException {
    IllegalStateException e =
            .build();

        assertThrows(URISyntaxException.class, () -> Uri.parse("http://[::1%25foo\\bar]"));
    assertThat(uri.getHost()).isEqualTo("[2001:dB8::7]");
    assertThat(uri.getFragment()).isEqualTo("NO");
  }
    assertThat(e).hasMessageThat().contains("Invalid character in fragment");
    assertThat(uri.getRawFragment()).isEqualTo("%4e%4F");
  public void builder_hasAuthority_pathStartsWithSlash_throws() throws URISyntaxException {
        .isEqualTo(or(Uri.unreservedChars, Uri.subDelimsChars, bitSetOf(':', '@')));
  @Test
    assertThat(Uri.schemeChars)
    }
  }
  @Test
    URISyntaxException e =
    assertThat(uri.isPathAbsolute()).isFalse();
    assertThat(uri.getScheme()).isEqualTo("scheme");
    Uri uri = Uri.newBuilder().setScheme("scheme").setHost("host").setPort(80).build();

  public void parse_ipv6ScopedPercentEncodedLiteral() throws URISyntaxException {
  public void parse_invalidCharactersInUserinfo_throws() {
    assertThat(uri.getRawHost()).isEqualTo("[2001:db8::7]");

  @Test
  }
    uri = Uri.create("s://auth?");
    assertThat(uri.getQuery()).isEqualTo("q%uery");
    assertThat(uri.getHost()).isEqualTo("host");
            .setPath("/CdE") // #section-6.2.2.1 says the rest are assumed to be case-sensitive
  @Test
    Uri uri = Uri.parse("scheme://[2001:db8::7]:012345");

    assertThat(uri.getRawQuery()).isEqualTo("%4c%4D");
    assertThat(uri.getHost()).isEqualTo("a-b");
    assertThat(uri.getHost()).isEqualTo("aBJK");
import org.junit.runner.RunWith;
    assertThat(uri.getUserInfo()).isEqualTo("user.name:pass.word");
            .setPath("/p%20ath")
  }
    assertThat(uri.getRawHost()).isEqualTo("[::1%25lo]");
    assertThat(e).hasMessageThat().contains("Invalid character in scheme");

    assertThat(uri.isAbsolute()).isTrue();
  }
    assertThat(Uri.pChars)
    assertThat(Uri.alphaChars).isEqualTo(or(bitSetOfRange('A', 'Z'), bitSetOfRange('a', 'z')));
    assertThat(e.getMessage()).contains("Cannot set port without host");
            .setScheme("hTtP") // #section-3.1 says producers (Builder) should normalize to lower.
    assertThat(uri.isAbsolute()).isTrue();
    assertThat(uri.getFragment()).isNull();
            .setPath("")

import java.net.Inet6Address;
    assertThat(uri.getRawUserInfo()).isEqualTo("user%2Ename:pass%2Eword");
    assertThat(uri.toString()).isEqualTo("s://u%40@a%5B%5D/p:/@?q/?#f/?");
        Uri.newBuilder()
    } catch (IllegalArgumentException e) {
    assertThat(uri.getPath()).isEmpty();
    Uri uri = Uri.parse("mailto:ceo@company.com?subject=raise");
  }
    // scoped name. There's actually no way to hermetically create an Inet6Address with a scope name
    assertThat(uri.getRawAuthority()).isEqualTo("host:");
        .addEqualityGroup(Uri.create("scheme:path#fragment"))
  public void parse_invalidCharactersInPort_throws() {

    assertThat(uri.getPort()).isEqualTo(-1);
    assertThat(uri.getHost()).isEqualTo("[fe80::1%foo-bar/blah]");
        Uri.newBuilder()
    assertThat(uri.getPathSegments()).containsExactly("foo", "bar");
  public void parse_nonAsciiCharacterInPath_throws() throws URISyntaxException {
    assertThat(e).hasMessageThat().contains("Invalid character in path");
    new EqualsTester()
  }
        assertThrows(

    assertThat(uri.getAuthority()).isNull();

  }


    Uri uri =
        .testEquals();
    assertThat(uri.getHost()).isEqualTo("[2001:db8::7]");
    assertThat(uri.getScheme()).isEqualTo("scheme");
    assertThat(uri.getAuthority()).isNull();
        Uri.newBuilder()
        assertThrows(
    assertThat(Uri.genDelimsChars).isEqualTo(bitSetOf(':', '/', '?', '#', '[', ']', '@'));
    URISyntaxException e =
    assertThat(uri.getPathSegments()).containsExactly("foo", "");
    assertThat(uri.getPathSegments()).containsExactly("/dev/null@example.com");

    assertThat(uri.getRawHost()).isEqualTo("[fe80::1%25foo-bar%2Fblah]");
      address = (Inet6Address) InetAddresses.forString("::1%lo");
  }


package io.grpc;
    Uri uri = Uri.parse("scheme://authority/path?query");
    Inet6Address address;
  @Test
  public void builder_ipv6ScopedLiteral_numeric() throws UnknownHostException {
        assertThrows(URISyntaxException.class, () -> Uri.parse("schem e://authority/path"));
  @Test
    assertThat(uri.getUserInfo()).isEmpty();
            .setUserInfo("u@")
        Uri.newBuilder()
        .addEqualityGroup(Uri.create("scheme:"))
            Uri.create("scheme://authority/path?query#fragment"))
    assertThat(Uri.fragmentChars).isEqualTo(or(Uri.pChars, bitSetOf('/', '?')));
  }
  @Test
    assertThat(uri.getScheme()).isEqualTo("scheme");
    assertThat(e).hasMessageThat().contains("Invalid character in userInfo");
    assertThat(uri.isPathAbsolute()).isFalse();
    URISyntaxException e = assertThrows(URISyntaxException.class, () -> Uri.parse("scheme:/p ath"));
    URISyntaxException e =
            .setPath("/p:/@")
import org.junit.runners.JUnit4;
  public void parse_ipv6Literal_noPort() throws URISyntaxException {
    assertThat(uri.isPathRootless()).isTrue();
  public void equalsAndHashCode() {
  }
  }
  @Test
    assertThat(uri.isPathRootless()).isFalse();

  @Test
 * See the License for the specific language governing permissions and
    Uri uri = Uri.parse("s://a/%E2%82%AC");
    IllegalArgumentException e =
  @Test
  @Test
    assertThat(uri.getQuery()).isEqualTo("query");
    Uri uri = Uri.parse("s://user%2Ename:pass%2Eword@a%2db:1234/p%20ath?q%20uery#f%20ragment");

  }
  @Test
  public void parse_invalidBackslashInUserinfo_throws() {

