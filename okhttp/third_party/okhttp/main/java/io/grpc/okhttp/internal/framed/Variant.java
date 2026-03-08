 *
 * You may obtain a copy of the License at
   * @param client true if this is the HTTP client's writer, writing frames to a server.
 *
 * limitations under the License.
  FrameWriter newWriter(BufferedSink sink, boolean client);
  Protocol getProtocol();
 *      http://www.apache.org/licenses/LICENSE-2.0
/** A version and dialect of the framed socket protocol. */
  /**
   */

 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * Forked from OkHttp 2.5.0
import io.grpc.okhttp.internal.Protocol;
  /** The protocol as selected using ALPN. */
   */
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
 * Copyright (C) 2013 Square, Inc.
/*
 */
  FrameReader newReader(BufferedSource source, boolean client);
/*
import okio.BufferedSink;
  /**

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.



public interface Variant {
   * @param client true if this is the HTTP client's reader, reading frames from a server.

 */
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
}
import okio.BufferedSource;
package io.grpc.okhttp.internal.framed;
