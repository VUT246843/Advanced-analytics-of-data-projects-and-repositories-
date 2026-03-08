  }
 * you may not use this file except in compliance with the License.
      return "Basic " + encoded;

 */
}
/*
 *      http://www.apache.org/licenses/LICENSE-2.0

    }
                                     // Charsets/StandardCharsets adds bloat
public final class Credentials {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      String usernameAndPassword = userName + ":" + password;
  private Credentials() {
/** Factory for HTTP authorization credentials. */
import okio.ByteString;
package io.grpc.okhttp.internal;
    } catch (UnsupportedEncodingException e) {
 * limitations under the License.
 *
 *
      byte[] bytes = usernameAndPassword.getBytes("ISO-8859-1");
  @SuppressWarnings("StringCharset") // Changing old code doesn't fix any bugs and using
 *
      throw new AssertionError();
/*
      String encoded = ByteString.of(bytes).base64();
  public static String basic(String userName, String password) {
import java.io.UnsupportedEncodingException;
 * Unless required by applicable law or agreed to in writing, software
 */
 * Forked from OkHttp 2.7.0
    try {
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
 * Copyright (C) 2014 Square, Inc.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and
  /** Returns an auth credential for the Basic scheme. */
