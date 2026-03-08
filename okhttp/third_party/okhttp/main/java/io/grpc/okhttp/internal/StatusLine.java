  public final int code;
}
  }
  public final Protocol protocol;
      throw new ProtocolException("Unexpected status line: " + statusLine);
    return result.toString();
      codeStart = 4;

    StringBuilder result = new StringBuilder();
    this.message = message;
  }
  public final String message;
      message = statusLine.substring(codeStart + 4);
        throw new ProtocolException("Unexpected status line: " + statusLine);
      }

      if (httpMinorVersion == 0) {
        protocol = Protocol.HTTP_1_0;
        throw new ProtocolException("Unexpected status line: " + statusLine);
    return new StatusLine(protocol, code, message);
  public static final int HTTP_PERM_REDIRECT = 308;
    } catch (NumberFormatException e) {
        protocol = Protocol.HTTP_1_1;
import java.net.ProtocolException;
    int codeStart;


  public StatusLine(Protocol protocol, int code, String message) {
      throw new ProtocolException("Unexpected status line: " + statusLine);
    if (statusLine.length() < codeStart + 3) {
      protocol = Protocol.HTTP_1_0;
  /** Numeric status code, 307: Temporary Redirect. */
public final class StatusLine {
      } else if (httpMinorVersion == 1) {
/*
    this.code = code;
      throw new ProtocolException("Unexpected status line: " + statusLine);
    // 0 1 2 3 4 5 6 7 8 9 0 1 2 3 4 5 6 7 8 9 0 1 2 3 4 5 6 7 8 9 0
    int code;
/** An HTTP response status line like "HTTP/1.1 200 OK". */
    // Parse an optional response message like "OK" or "Not Modified". If it
    }
  @Override public String toString() {
 * Forked from OkHttp 2.7.0
      codeStart = 9;
 */
import java.io.IOException;
    if (statusLine.startsWith("HTTP/1.")) {
    result.append(protocol == Protocol.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
    try {
    if (statusLine.length() > codeStart + 3) {
    // Parse response code like "200". Always 3 digits.
    result.append(' ').append(code);
      // Shoutcast uses ICY instead of "HTTP/1.0".
  }
    }
      int httpMinorVersion = statusLine.charAt(7) - '0';
    }
    Protocol protocol;
    // exists, it is separated from the response code by a space.

    // Parse protocol like "HTTP/1.1" followed by a space.
      }
package io.grpc.okhttp.internal;
    } else if (statusLine.startsWith("ICY ")) {
      result.append(' ').append(message);
  public static StatusLine parse(String statusLine) throws IOException {

      if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
    this.protocol = protocol;
      } else {
    } else {

      }

      if (statusLine.charAt(codeStart + 3) != ' ') {
    }

      code = Integer.parseInt(statusLine.substring(codeStart, codeStart + 3));
  public static final int HTTP_TEMP_REDIRECT = 307;
    String message = "";
        throw new ProtocolException("Unexpected status line: " + statusLine);
    // H T T P / 1 . 1   2 0 0   T e m p o r a r y   R e d i r e c t
  public static final int HTTP_CONTINUE = 100;

    if (message != null) {
    }
