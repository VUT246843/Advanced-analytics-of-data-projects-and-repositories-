/*

      return 0x3F; //FIXME failed to decode UTF-8 char - return '?'
/*
        }
        case ';':
    if (pos + 4 >= length) {
      pos++;
          // need to figure out whether space defines
        res = res & 0x07;
        //FIXME: escaping is allowed only for leading or trailing space char
        pos++;
    // mark the beginning of attribute type
      attType = nextAT();
      }
      for (int i = 0; i < count; i++) {
    } else if (b2 >= 'A' && b2 <= 'F') {
        return null;
            return new String(chars, beg, cur - beg);
      if (pos >= length) {
    }
    int b1, b2;
    beg = 0;

      } else if (res <= 239) { // three bytes: E0-EF
    pos++;
    // significant values of repeated attributes occur first.
    } else {
      if (pos == length) {
    // encoded byte array  must be not less then 4 and must be even number
 *  limitations under the License.
          }
          pos++;
    end = pos;
    end = 0;
      b1 = b1 - '0';
        end = pos;
    b1 = chars[position];
    pos++;
package io.grpc.okhttp.internal;
    if (res < 128) { // one byte: 0-7F
    if (pos == length) {

    if (pos >= length) {

    if (hexLen < 5 || (hexLen & 1) == 0) {
  private String escapedAV() {
      }
      case '>':
          || chars[pos] == ';') {
        // enclosing quotation was found

        if (pos == length || chars[pos] != '\\') {
  /** Temporary variable to store positions of the currently parsed item. */
    end = beg;
    pos++;

        pos++;
  @SuppressWarnings("NarrowingCompoundAssignment")
        // shift char: required for string with escaped chars
  // gets quoted attribute value: QUOTATION *( quotechar / pair ) QUOTATION
      String attValue = "";
          attValue = hexAV();
    }
    }
          return new String(chars, beg, end - beg);
        res = res & 0x1F;
        chars[pos] += 32; //to low case
    }
        throw new IllegalStateException("Malformed DN: " + dn);
    }
   *
          attValue = escapedAV();
  // gets string attribute value: *( stringchar / pair )
    }
      // due to the RFC2253 formatting. So take the first match
  public DistinguishedNameParser(X500Principal principal) {
      case ' ':
        break;
      case '<':
 *
  private final String dn;
  }

        break;
   */
      }
      int b;
    // skip trailing space chars before comma or semicolon.
  // According to BNF syntax:
      case '"':
        default:
        throw new IllegalStateException("Malformed DN: " + dn);
        count = 1;
        // interpreted as UTF-8 char. It only contains an example of such DN.
    end = pos;
    // mark the end of attribute type
}
      int count;
      if (chars[pos] == ' ') {
        pos++;
      // looks for space and component separators
  }
      return null;
        break;

 * Forked from OkHttp 2.5.0
  // decodes UTF-8 char
      case '\\':




        pos++; //FIXME tmp
  }
              || chars[pos] == ';') {
    // skip trailing space chars between attribute type and '='
        // RFC doesn't explicitly say that escaped hex pair is
  public String findMostSpecific(String attributeType) {
      pos++;
    for (; pos < length && chars[pos] == ' '; pos++) {
      throw new IllegalStateException("Malformed DN: " + dn);
        case '\\':
    for (; pos < length && chars[pos] != '=' && chars[pos] != ' '; pos++) {
      // we see.
        return null;
    for (int i = 0, p = beg + 1; i < encoded.length; p += 2, i++) {
      throw new IllegalStateException("Malformed DN: " + dn);
          //empty attribute value

 */
      if (attType == null) {
    }
      b1 = b1 - 87; // 87 = 'a' - 10
    // (compatibility with RFC 1779)
      throw new IllegalStateException("Unexpected end of DN: " + dn);
        if ((b & 0xC0) != 0x80) {
      } else {
    // verify length of hex string
    if ((end - beg > 4) && (chars[beg + 3] == '.')
 *  this work for additional information regarding copyright ownership.
/**
      for (; pos < length && chars[pos] != '=' && chars[pos] == ' '; pos++) {

    }
      default:
      return (char) res;
final class DistinguishedNameParser {
        case ',':
    return new String(chars, beg, end - beg);
      }
    if (chars[pos] == ' ') {
    // get byte encoding from string representation
  }


          chars[end++] = getEscaped();
    // (compatibility with RFC 1779)
  // specified 'position' and the next char
 *
          // separator char has been found
    // attribute type chars
      case '*':
  }

          break;
      if (chars[pos] == '"') {
  private int cur;
    pos = 0;

  // see http://www.unicode.org for UTF-8 bit distribution table
      // encoded byte array  must be not less then 4 c
    // (compatibility with RFC 1779)
      }
      } else if (chars[pos] == '\\') {
        for (; pos < length && chars[pos] == ' '; pos++) {

      throw new IllegalStateException("Unexpected end of DN: " + dn);
      }
        throw new IllegalStateException("Unexpected end of DN: " + dn);
    this.dn = principal.getName(X500Principal.RFC2253);
      case '_':
    }
        // skip trailing space chars before comma or semicolon.
      } else if (chars[pos] >= 'A' && chars[pos] <= 'F') {

            // separator char or the end of DN has been found
      throw new IllegalStateException("Unexpected end of DN: " + dn);
  // returns escaped char

      }
      }
  private int end;
      case '+':
      encoded[i] = (byte) getByte(p);
          for (; pos < length && chars[pos] == ' '; pos++) {
    }
    // order of the underlying ASN.1 encoding, so that the most
 * string value from a DN. It doesn't support values in the hex-string style.
 *  Unless required by applicable law or agreed to in writing, software
    int res = getByte(pos);
        count = 2;
  private char getUTF8() {
        case '+':
    for (; pos < length && chars[pos] == ' '; pos++) {
        && (chars[beg + 1] == 'I' || chars[beg + 1] == 'i')
  }
        return getUTF8();
        chars[end] = chars[pos];
        count = 3;
    }

        chars[end] = getEscaped();
      pos++;
  // Returns byte representation of a char pair
          pos++;
      // Values are ordered from most specific to least specific
    pos++; //skip '=' char
  //                    / "a" / "b" / "c" / "d" / "e" / "f"
 *  the License.  You may obtain a copy of the License at
  private String hexAV() {

 *  distributed under the License is distributed on an "AS IS" BASIS,

    while (true) {
    } else if (b1 >= 'A' && b1 <= 'F') {
      if (pos == length) {
    }

   * @param attributeType attribute type to look for (e.g. "ca")

        return attValue;
      } else if (chars[pos] != '+') {

      return (char) res;
      b1 = b1 - 55; // 55 = 'A' - 10
        end = pos;

      }
    chars = dn.toCharArray();
      if (pos == length || chars[pos] == '+' || chars[pos] == ','
      if (chars[pos] != '=' || pos == length) {
        return chars[pos];
        case '"':
    beg = pos;
    beg = pos;
      }
 * A distinguished name (DN) parser. This parser only supports extracting a
    int hexLen = end - beg; // skip first '#' char
  private final int length;
        throw new IllegalStateException("Unexpected end of DN: " + dn);
    }
  private int pos;
    cur = 0;
          // the end of attribute value or not
  /**

      case '%':
      case ',':
      if (chars[pos] == ',' || chars[pos] == ';') {
  // gets next attribute type: (ALPHA 1*keychar) / oid
        return new String(chars, beg, end - beg);
    }
    while (true) {
      beg += 4;

  private int beg;
      b2 = b2 - 55; // 55 = 'A' - 10
          }
 */
            chars[end++] = ' ';
        case '+':
 *  The ASF licenses this file to You under the Apache License, Version 2.0
  }
  private char getEscaped() {
    if (b1 >= '0' && b1 <= '9') {
   * for an attribute type, or null if none found.
      end++;
      if (attributeType.equalsIgnoreCase(attType)) {
    } else if (res >= 192 && res <= 247) {
  private String quotedAV() {
      throw new IllegalStateException("Unexpected end of DN: " + dn);
          cur = end;

      } else { // four bytes: F0-F7

        pos++;
          chars[end++] = ' ';
        b = getByte(pos);
    for (; pos < length && chars[pos] == ' '; pos++) {
 *  See the License for the specific language governing permissions and
    }
        case ' ':

    while (true) {
        case '#':
  private int getByte(int position) {
    }
          pos++;
      // accept any char except space and '='
      }
          break;
    if (position + 1 >= length) {
          if (pos == length || chars[pos] == ',' || chars[pos] == '+'
    }
    }
 *  Licensed to the Apache Software Foundation (ASF) under one or more
    switch (chars[pos]) {
  /** Distinguished name characters. */
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    if (pos == length) {
    // Initialize internal state.
    } else if (b2 >= 'a' && b2 <= 'f') {
    }
    String attType = nextAT();
    } else if (b1 >= 'a' && b1 <= 'f') {
        && (chars[beg + 2] == 'D' || chars[beg + 2] == 'd')) {

    if (attType == null) {
      throw new IllegalStateException("Malformed DN: " + dn);
          return 0x3F; //FIXME failed to decode UTF-8 char - return '?'
  }
      }
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
    // comma or semicolon (compatibility with RFC 1779)
    // in case of oid attribute type skip its prefix: "oid." or "OID."

      return null; // reached the end of DN
 *  contributor license agreements.  See the NOTICE file distributed with
        case ',':
        && (chars[beg] == 'O' || chars[beg] == 'o')

      case '=':
        case ';': // compatibility with RFC 1779: semicolon can separate RDNs
  private char[] chars;
      // we don't follow exact BNF syntax here:
        res = (res << 6) + (b & 0x3F);
    return (b1 << 4) + b2;
    // skip preceding space chars, they can present after
          // escaped char

    beg = pos;
    pos++; //FIXME tmp
    // skip space chars between '=' and attribute value

      if (pos >= length) {
    return new String(chars, beg, end - beg);
  // hexchar    = DIGIT / "A" / "B" / "C" / "D" / "E" / "F"
          attValue = quotedAV();

  // The char pair is composed of DN char in


      }
    beg = pos; // store '#' position

        res = res & 0x0F;
        // the end of DN has been found
    this.length = this.dn.length();

          chars[end++] = chars[pos];

        // (compatibility with RFC 1779)
      b2 = b2 - '0';
      switch (chars[pos]) {
          break;
   * Parses the DN and returns the most significant attribute value
      switch (chars[pos]) {
          return 0x3F; //FIXME failed to decode UTF-8 char - return '?'
        }
import javax.security.auth.x500.X500Principal;
      if (res <= 223) { // two bytes: C0-DF
      case ';':
    }
          break;
 *  (the "License"); you may not use this file except in compliance with
      }
      case '#':
    byte[] encoded = new byte[hexLen / 2];
      // check for end of attribute value
    pos++;



        }
    // (compatibility with RFC 1779)
 */

    return new String(chars, beg, hexLen);
      b2 = b2 - 87; // 87 = 'a' - 10

  private String nextAT() {
      }
    b2 = chars[position + 1];

    } else {
    if (b2 >= '0' && b2 <= '9') {
    } else {

    while (true) {

        default:
  }
    // RFC2253 is used to ensure we get attributes in the reverse
    }

  // gets hex string attribute value: "#" hexstring
          break;
      }

