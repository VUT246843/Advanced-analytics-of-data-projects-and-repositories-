
    }
  /** When the returned socket is closed, {@code socket} must be closed. */
import io.grpc.InternalChannelz;

import java.net.Socket;
  }
 *
/** Handshakes new connections. */
import com.google.common.base.Preconditions;

        Socket socket, Attributes attributes, InternalChannelz.Security securityInfo) {
import io.grpc.Attributes;
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
    public final InternalChannelz.Security securityInfo;
 * See the License for the specific language governing permissions and
    public final Attributes attributes;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
}
import java.io.IOException;
      this.attributes = Preconditions.checkNotNull(attributes, "attributes");
    public final Socket socket;
interface HandshakerSocketFactory {
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
    public HandshakeResult(
 * limitations under the License.
      this.securityInfo = securityInfo;
 * Copyright 2022 The gRPC Authors

 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 */
/*
  HandshakeResult handshake(Socket socket, Attributes attributes) throws IOException;
      this.socket = Preconditions.checkNotNull(socket, "socket");
  static final class HandshakeResult {
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Unless required by applicable law or agreed to in writing, software
package io.grpc.okhttp;

