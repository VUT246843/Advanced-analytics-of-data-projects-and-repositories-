  /**
   * Returns a description of the test case.
  RST_AFTER_HEADER("server resets stream after sending header"),
 *
    Preconditions.checkNotNull(s, "s");
 *
  RST_AFTER_DATA("server resets stream after sending data"),
    } catch (IllegalArgumentException ex) {
  }
    this.description = description;
package io.grpc.testing.integration;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.

 *     http://www.apache.org/licenses/LICENSE-2.0


  RST_DURING_DATA("server resets stream in the middle of sending data"),
  GOAWAY("server sends goaway after first request and asserts second request uses new connection"),
  Http2TestCases(String description) {
    }
    return description;
}
   */
 * Unless required by applicable law or agreed to in writing, software
  MAX_STREAMS("server verifies that the client respects MAX_STREAMS setting");
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
      throw new IllegalArgumentException("Invalid test case: " + s);
 * Licensed under the Apache License, Version 2.0 (the "License");
   * matching is case insensitive.
 */
 * See the License for the specific language governing permissions and
/*
  private final String description;
 * You may obtain a copy of the License at
  /**
public enum Http2TestCases {
   */
import com.google.common.base.Preconditions;



 * Copyright 2016 The gRPC Authors
  PING("server sends pings during request and verifies client response"),
  }

/**
  public String description() {
 */
      return Http2TestCases.valueOf(s.toUpperCase(Locale.ROOT));
   * Returns the {@link Http2TestCases} matching the string {@code s}. The
import java.util.Locale;
 * Enum of HTTP/2 interop test cases.
  }
 *
    try {
  public static Http2TestCases fromString(String s) {
