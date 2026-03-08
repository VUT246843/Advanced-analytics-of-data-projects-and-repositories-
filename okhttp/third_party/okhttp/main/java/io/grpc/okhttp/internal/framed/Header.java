  public static final ByteString RESPONSE_STATUS = ByteString.encodeUtf8(":status");
    this(ByteString.encodeUtf8(name), ByteString.encodeUtf8(value));

    if (other instanceof Header) {

  final int hpackSize;
/*

/** HTTP header: the name is an ASCII string, but the value can be UTF-8. */

    return false;
      return this.name.equals(that.name)
    result = 31 * result + name.hashCode();
 * Forked from OkHttp 2.5.0

  }
  // Special header names defined in the SPDY and HTTP/2 specs.
    this.hpackSize = 32 + name.size() + value.size();
  @Override public boolean equals(Object other) {
  /** Value in UTF-8 encoding. */
    this.value = value;
      Header that = (Header) other;
public final class Header {

import okio.ByteString;
  public final ByteString name;
  }
 */
    return String.format("%s: %s", name.utf8(), value.utf8());
  public static final ByteString TARGET_SCHEME = ByteString.encodeUtf8(":scheme");
    int result = 17;
  public Header(ByteString name, String value) {
  }
}
  /** Name in case-insensitive ASCII encoding. */
  @Override public int hashCode() {

  @Override public String toString() {
  // TODO: search for toLowerCase and consider moving logic here.
  }
package io.grpc.okhttp.internal.framed;
    return result;

  public Header(String name, String value) {
  public static final ByteString TARGET_METHOD = ByteString.encodeUtf8(":method");
  public Header(ByteString name, ByteString value) {
    this(name, ByteString.encodeUtf8(value));
  }
    this.name = name;
          && this.value.equals(that.value);
  }

    }
  public static final ByteString TARGET_HOST = ByteString.encodeUtf8(":host"); // spdy/3
  public final ByteString value;
  public static final ByteString TARGET_AUTHORITY = ByteString.encodeUtf8(":authority"); // HTTP/2
    result = 31 * result + value.hashCode();
  public static final ByteString VERSION = ByteString.encodeUtf8(":version"); // spdy/3

  public static final ByteString TARGET_PATH = ByteString.encodeUtf8(":path");
