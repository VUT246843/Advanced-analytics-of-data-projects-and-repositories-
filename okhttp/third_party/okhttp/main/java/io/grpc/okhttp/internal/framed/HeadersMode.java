 *      http://www.apache.org/licenses/LICENSE-2.0

 * distributed under the License is distributed on an "AS IS" BASIS,
  SPDY_REPLY,
  public boolean failIfStreamAbsent() {
  /** Returns true if it is an error these headers to create a new stream. */
   * Returns true if it is an error these headers to be update existing headers
  /**
 */

   * response.
 *
 */
 * you may not use this file except in compliance with the License.
    return this == SPDY_REPLY;

  }
public enum HeadersMode {
  }
 * limitations under the License.
  /** Returns true if it is an error these headers to update an existing stream. */
 * See the License for the specific language governing permissions and
    return this == SPDY_HEADERS;
  public boolean failIfHeadersAbsent() {
  SPDY_HEADERS,
   */

package io.grpc.okhttp.internal.framed;
  }
   * Returns true if it is an error these headers to be the initial headers of a


/*
 * Licensed under the Apache License, Version 2.0 (the "License");
    return this == SPDY_REPLY || this == SPDY_HEADERS;
  SPDY_SYN_STREAM,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public boolean failIfStreamPresent() {
 * Forked from OkHttp 2.5.0
   * of a response.
  public boolean failIfHeadersPresent() {
}
  HTTP_20_HEADERS;
  /**
   */
 * You may obtain a copy of the License at
 *
 * Copyright (C) 2013 Square, Inc.
/*
 *
    return this == SPDY_SYN_STREAM;
 * Unless required by applicable law or agreed to in writing, software
  }
