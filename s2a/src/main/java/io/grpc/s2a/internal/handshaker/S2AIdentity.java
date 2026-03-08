 *
    checkNotNull(hostname);

 * See the License for the specific language governing permissions and


  /** Returns an {@link S2AIdentity} instance with {@code identity} set. */
  }
public final class S2AIdentity {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * may be formatted as a SPIFFE ID or as a hostname.
  }
}
  public static S2AIdentity fromUid(String uid) {
package io.grpc.s2a.internal.handshaker;
  /** Returns an {@link S2AIdentity} instance with SPIFFE ID set to {@code spiffeId}. */
 * Unless required by applicable law or agreed to in writing, software
 */
  public static S2AIdentity fromIdentity(Identity identity) {
 * you may not use this file except in compliance with the License.

import com.google.s2a.proto.v2.Identity;
 * You may obtain a copy of the License at
  /** Returns an {@link S2AIdentity} instance with hostname set to {@code hostname}. */
@ThreadSafe
  public static S2AIdentity fromSpiffeId(String spiffeId) {
  public Identity getIdentity() {
    this.identity = identity;
    return new S2AIdentity(Identity.newBuilder().setUid(uid).build());
    return new S2AIdentity(Identity.newBuilder().setHostname(hostname).build());
    return identity;
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
 *
 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
  public static S2AIdentity fromHostname(String hostname) {
  }
  private S2AIdentity(Identity identity) {
  private final Identity identity;
    return new S2AIdentity(Identity.newBuilder().setSpiffeId(spiffeId).build());
    checkNotNull(spiffeId);

  /** Returns the proto {@link Identity} representation of this identity instance. */

  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
import static com.google.common.base.Preconditions.checkNotNull;
  }

/*
/**
import com.google.errorprone.annotations.ThreadSafe;
    return new S2AIdentity(identity == null ? Identity.getDefaultInstance() : identity);

 * Copyright 2024 The gRPC Authors
 * Stores an identity in such a way that it can be sent to the S2A handshaker service. The identity
    checkNotNull(uid);
  /** Returns an {@link S2AIdentity} instance with UID set to {@code uid}. */

