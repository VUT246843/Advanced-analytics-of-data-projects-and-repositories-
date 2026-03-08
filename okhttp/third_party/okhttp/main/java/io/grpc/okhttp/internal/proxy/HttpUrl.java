        // Skip this character.
     * @param host either a regular hostname, International Domain Name, IPv4 address, or IPv6
   */

      //
      return 443;
          longestRunLength = currentRunLength;

      return this;
      if (b != address.length) {
      return domainToAscii(percentDecoded);
  }
    private static boolean decodeIpv4Suffix(
      for (int i = 0; i < address.length; ) {
  public static final class Builder {
          i++;
    return url.hashCode();
      // address. Here's a sample:

      return this;
      this.host = encoded;
        }
        if (result.isEmpty()) return null;
        int value = 0;
    return encoded.substring(pos, limit);
        for (; i < limit; i++) {
        // The WHATWG Host parsing rules accepts some character codes which are invalid by
  }
   */
    Buffer utf8Buffer = null; // Lazily allocated.
        if (b == address.length) return null; // Too many groups.
          int hexDigit = decodeHexDigit(c);


        }

  private final String scheme;
      for (int i = pos; i < limit; ) {

 */
      if (percentDecoded.startsWith("[") && percentDecoded.endsWith("]")) {
        throw new AssertionError();
          try {
          value = (value << 4) + hexDigit;
      }
      return false;
        InetAddress inetAddress = decodeIpv6(percentDecoded, 1, percentDecoded.length() - 1);

        return out.readUtf8();
        }
        String result = IDN.toASCII(input).toLowerCase(Locale.US);
      if (alreadyEncoded
      result.append(scheme);
          continue;
    }

        // This character doesn't need encoding. Just copy it over.
import java.net.InetAddress;
      int b = 0;

    // Fast path: no characters in [pos..limit) required decoding.
        this.scheme = "https";
/*
        // Percent encode this character.
        if (groupLength == 0) return false; // No digits.
      }
   * scheme. For example, this returns 8443 for {@code https://square.com:8443/} and 443 for {@code
  }
 * Helper class to build a proxy URL.

  private HttpUrl(Builder builder) {
   * https://square.com/}. The result is in {@code [1..65535]}.
    private static String domainToAscii(String input) {
          }
    }
            throw new IndexOutOfBoundsException(e.getMessage());
      return -1;
          i += 2;

      // Start by percent decoding the host. The WHATWG spec suggests doing this only after we've

              || codePoint == 0x7f
          if (i == limit) break;
        // Encode '+' as '%2B' since we permit ' ' to be encoded as either '+' or '%20'.
        // We've successfully read a group. Assign its value to our byte array.
     * {@code ☃.net} to {@code xn--n3h.net}, and {@code WwW.GoOgLe.cOm} to {@code www.google.com}.
        throw new IllegalArgumentException("scheme == null");
        }
     * contains unsupported ASCII characters.
        byte[] address = inetAddress.getAddress();
          } else if (input.regionMatches(i, ".", 0, 1)) {
  /** Canonical URL. */
  }
 */
    }
        }
import java.util.Arrays;
      codePoint = input.codePointAt(i);
      } catch (IllegalArgumentException e) {
      //      after: { 11, 11, 22, 22, 33, 33, 00, 00, 00, 00, 00, 00, 77, 77, 88, 88 }
        int d2 = decodeHexDigit(encoded.charAt(i + 2));
        address[b++] = (byte) (value & 0xff);
        // Read a delimiter.
      for (int i = 0; i < hostnameAscii.length(); i++) {
      }
          if (input.charAt(i) != '.') return false; // Wrong delimiter.
    /**

        address[b++] = (byte) value;
}
      }
      }
        if (b != addressOffset) {
      if (host.indexOf(':') != -1) {
          longestRunOffset = currentRunOffset;
        if (i + 2 <= limit && input.regionMatches(i, "::", 0, 2)) {
      return this;
      String percentDecoded = percentDecode(input, pos, limit, false);
    int effectivePort() {
  }
            break;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    private static String inet6AddressToAscii(byte[] address) {
        }
    }
      if (scheme == null) throw new IllegalStateException("scheme == null");
  @Override public int hashCode() {
      }
          if (hexDigit == -1) break;
          if (i > 0) result.writeByte(':');
    return -1;
    this.port = builder.effectivePort();

            fakeEofExceptionMethod(); // Okio 2.x can throw EOFException from readByte()
        // Slow path: the character at i requires decoding!
    if (c >= 'A' && c <= 'F') return c - 'A' + 10;
        result.append(host);
      for (int i = pos; i < limit; ) {
        }
   * Returns the host address suitable for use with {@link InetAddress#getAllByName(String)}. May
      Buffer result = new Buffer();

        result.append(':');
        char c = hostnameAscii.charAt(i);
          if (value > 255) return false; // Value out of range.
        out.writeUtf8(encoded, pos, i);
  }
  static int decodeHexDigit(char c) {
    public Builder() {
    }
    }
      int longestRunLength = 0;
    Builder result = new Builder();

/**
    result.port = port != defaultPort(scheme) ? port : -1;
      // checked for IPv6 square braces. But Chrome does it first, and that's more lenient.
        if (i == longestRunOffset) {
      //      input: "1111:2222:3333::7777:8888"
        }

        // Read a group, one to four hex digits.
 */
    result.host = host;

        while (!utf8Buffer.exhausted()) {
    for (int i = pos; i < limit; i++) {
  }

 *      http://www.apache.org/licenses/LICENSE-2.0
 * limitations under the License.
     */
     */
        int groupOffset = i;
  private final String host;
package io.grpc.okhttp.internal.proxy;
        int groupLength = i - groupOffset;
    this.host = builder.host;
  static void canonicalize(Buffer out, String input, int pos, int limit,
    private static InetAddress decodeIpv6(String input, int pos, int limit) {
import java.net.UnknownHostException;
        Buffer out = new Buffer();
      }
        result.append('[');
      return 80;
  }
          b += 2;
 * Forked from OkHttp 2.7.0 com.squareup.okhttp.HttpUrl
      } else if (scheme.equalsIgnoreCase("http")) {
  private final String url;
      if (c == '%' || (c == '+' && plusIsSpace)) {
  }
    /** Decodes an IPv6 address like 1111:2222:3333:4444:5555:6666:7777:8888 or ::1. */
        int currentRunOffset = i;
        if (d1 != -1 && d2 != -1) {
  /** Either 80, 443 or a user-specified port. In range [1..65535]. */
          return true;
    public HttpUrl build() {
            b += 2; // We rewound two bytes and then added four.
          compress = b;
          out.writeByte((d1 << 4) + d2);
          i += longestRunLength;
 *
            int b = utf8Buffer.readByte() & 0xff;
      char c = encoded.charAt(i);
        // Check for the characters mentioned in the WHATWG Host parsing spec:
    int codePoint;
      // Go through the address looking for the longest run of 0s. Each group is 2-bytes.
        }
      return port != -1 ? port : defaultPort(scheme);
        }
        if (address.length == 16) return inet6AddressToAscii(address);
      { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };
        result.append(host);
 * Unless required by applicable law or agreed to in writing, software
  @Override public boolean equals(Object o) {
public final class HttpUrl {
            out.writeByte(HEX_DIGITS[b & 0xf]);
    public Builder host(String host) {
        while (i < 16 && address[i] == 0 && address[i + 1] == 0) {
      } else if (codePoint < 0x20

        // TODO: implement all label limits.
        if (c <= '\u001f' || c >= '\u007f') {
      if (host == null) throw new IllegalStateException("host == null");
        if (groupLength == 0 || groupLength > 4) return null; // Group is the wrong size.
          utf8Buffer = new Buffer();
  private final int port;
    this.scheme = builder.scheme;
        out.writeUtf8CodePoint(codePoint);
      }

      if (b != addressOffset + 4) return false; // Too few groups. We wanted exactly four.

        groupOffset = i;
    // If we're set to a default port, unset it in case of a scheme change.
            String input, int pos, int limit, byte[] address, int addressOffset) {

 * You may obtain a copy of the License at
        // (excluding the characters covered above).
      //

            // If we see a '.', rewind to the beginning of the previous group and parse as IPv4.
import java.util.Locale;


        Arrays.fill(address, compress, compress + (address.length - b), (byte) 0);

      return new HttpUrl(this);
    }
      }
        // definition for OkHttp's host header checks (and the WHATWG Host syntax definition). Here
        // We've successfully read a byte.
        return result;

  /** Returns either "http" or "https". */
          int group = (address[i] & 0xff) << 8 | (address[i + 1] & 0xff);

              && (codePoint == '\t' || codePoint == '\n' || codePoint == '\f' || codePoint == '\r')) {
            out.writeByte('%');

          if (input.regionMatches(i, ":", 0, 1)) {
        // Read a delimiter.
    return o instanceof HttpUrl && ((HttpUrl) o).url.equals(url);
  }
      } else if (scheme.equalsIgnoreCase("https")) {
    return scheme.equals("https");
        throw new AssertionError();
 *
        if (b == address.length) return false; // Too many groups.
   * be:
        // we rule out characters that would cause problems in host headers.
      byte[] address = new byte[16];
    }
          }
        // Read 1 or more decimal digits for a value in 0..255.
    /** Decodes an IPv4 address suffix of an IPv6 address, like 1111::5555:6666:192.168.0.1. */
    }

  }

   * otherwise.
              || encodeSet.indexOf(codePoint) != -1

        }
import java.io.EOFException;
        if (currentRunLength > longestRunLength) {
        if (compress == -1) return null; // Address didn't have compression or enough groups.
      } else {
      int groupOffset = -1;
    }
      result.append("://");
import java.net.IDN;

        throw new IllegalArgumentException("unexpected scheme: " + scheme);
  /**
    public Builder scheme(String scheme) {
  private static void fakeEofExceptionMethod() throws EOFException {}


        result.append(']');
  }
  /**
  /** Canonical hostname. */
/*
      String encoded = canonicalizeHost(host, 0, host.length());
          i += 2;
    if (c >= '0' && c <= '9') return c - '0';
  public int port() {
        int d1 = decodeHexDigit(encoded.charAt(i + 1));
      codePoint = encoded.codePointAt(i);
    private static String canonicalizeHost(String input, int pos, int limit) {
 * Copyright (C) 2015 Square, Inc.
  /**
      }
              || (codePoint == '%' && !alreadyEncoded)) {
      } else if (codePoint == '+' && plusIsSpace) {
 * Licensed under the Apache License, Version 2.0 (the "License");
        if (containsInvalidHostnameAsciiCodes(result)) {
      int effectivePort = effectivePort();
      // If the input is encased in square braces "[...]", drop 'em. We have an IPv6 address.
  static void percentDecode(Buffer out, String encoded, int pos, int limit, boolean plusIsSpace) {
    String host;
              || (codePoint >= 0x80 && asciiOnly)
  public String host() {
      }
  /** Either "http" or "https". */
          char c = input.charAt(i);
        // Confirm that the IDN ToASCII result doesn't contain any illegal characters.
        return null;
          value = (value * 10) + c - '0';
   */
        for (; i < limit; i++) {
      StringBuilder result = new StringBuilder();
      int b = addressOffset;
      //     before: { 11, 11, 22, 22, 33, 33, 00, 00, 77, 77, 88, 88, 00, 00, 00, 00  }
  public static int defaultPort(String scheme) {
          i += 2;

        }
 * distributed under the License is distributed on an "AS IS" BASIS,
      if (codePoint == '%' && i + 2 < limit) {
  private static final char[] HEX_DIGITS =


        if (inetAddress == null) return null;

 * you may not use this file except in compliance with the License.
      if (encoded == null) throw new IllegalArgumentException("unexpected host: " + host);
          return true;
        // Host is an IPv6 address.
   *   <li>A regular host name, like {@code android.com}.
  @Override public String toString() {
          return null;
    for (int i = pos; i < limit; i += Character.charCount(codePoint)) {
        out.writeUtf8(alreadyEncoded ? "+" : "%2B");
          if (value == 0 && groupOffset != i) return false; // Reject unnecessary leading '0's.

    }
    } else {
          // Compression "::" delimiter, which is anywhere in the input, including its prefix.
          if (i == 16) result.writeByte(':');
  public Builder newBuilder() {
      if (effectivePort != defaultPort(scheme)) {
      if (host == null) throw new IllegalArgumentException("host == null");
          result.writeByte(':');
  }
     * Performs IDN ToASCII encoding and canonicalize the result to lowercase. e.g. This converts
      return true; // Success.
    }
  }

    return port;
    return scheme;
        } else {
  }
        return InetAddress.getByAddress(address);

          result.writeHexadecimalUnsignedLong(group);
    this.url = builder.toString();
      // Emit each 2-byte group in hex, separated by ':'. The longest run of zeroes is "::".
    if (scheme.equals("http")) {
      } else {
    return host;
          if (compress != -1) return null; // Multiple "::" delimiters.
    }
      out.writeUtf8CodePoint(codePoint);
      if (scheme == null) {

      int compress = -1;
        int groupLength = i - groupOffset;
   * Returns the explicitly-specified port if one was provided, or the default port for this URL's
  static String percentDecode(String encoded, int pos, int limit, boolean plusIsSpace) {
    String scheme;
        if (" #%/:?@[\\]".indexOf(c) != -1) {
    public Builder port(int port) {
          } else {
    /**
      try {
    @Override public String toString() {

      // All done. If compression happened, we need to move bytes to the right place in the
      } else {

    int codePoint;
 * See the License for the specific language governing permissions and
     * {@code null} will be returned if the input cannot be ToASCII encoded or if the result
            out.writeByte(HEX_DIGITS[(b >> 4) & 0xf]);
        } else if (b != 0) {
    int port = -1;


      }
        }
        // U+0000, U+0009, U+000A, U+000D, U+0020, "#", "%", "/", ":", "?", "@", "[", "\", and "]"
        continue;
   *   <li>An encoded IDN, like {@code xn--n3h.net}.
      this.port = port;
      int longestRunOffset = -1;

          } catch (EOFException e) {
  public boolean isHttps() {
      return result.readUtf8();
        System.arraycopy(address, compress, address, address.length - (b - compress), b - compress);

        address[b++] = (byte) ((value >>> 8) & 0xff);
        percentDecode(out, encoded, i, limit, plusIsSpace);
      //          b: 10
    }
      //   compress: 6
   * Returns 80 if {@code scheme.equals("http")}, 443 if {@code scheme.equals("https")} and -1
            i++;
    return result;
    } else if (scheme.equals("https")) {
   *   <li>An IPv4 address, like {@code 127.0.0.1}.
    private static boolean containsInvalidHostnameAsciiCodes(String hostnameAscii) {
   * <ul>
   * </ul>
    for (int i = pos; i < limit; i += Character.charCount(codePoint)) {
        int currentRunLength = i - currentRunOffset;
      if (port <= 0 || port > 65535) throw new IllegalArgumentException("unexpected port: " + port);
        this.scheme = "http";
        out.writeByte(' ');
          char c = input.charAt(i);
      }
      }
      } catch (UnknownHostException e) {
import okio.Buffer;
        int value = 0;
          i += 2;
    }
      for (int i = 0; i < address.length; i += 2) {
          if (c < '0' || c > '9') break;
 *


                           String encodeSet, boolean alreadyEncoded, boolean plusIsSpace, boolean asciiOnly) {
        if (utf8Buffer == null) {
      }
    return url;
   *   <li>An IPv6 address, like {@code ::1}. Note that there are no square braces.
        result.append(effectivePort);
    }
    result.scheme = scheme;
            return null; // Wrong delimiter.

     *     address.
  public String scheme() {
    if (c >= 'a' && c <= 'f') return c - 'a' + 10;
            if (!decodeIpv4Suffix(input, groupOffset, limit, address, b - 2)) return null;
        utf8Buffer.writeUtf8CodePoint(codePoint);

      } else if (codePoint == '+' && plusIsSpace) {
      return result.toString();
      try {
    }
          // Group separator ":" delimiter.
