 * (https://source.android.com/security/app-sandbox).

 *
 * one). If you want the uid to pass to some other Android API, consider one of the static wrapper
   * <p>Intentionally non-public to prevent misuse.
 * Copyright 2023 The gRPC Authors
public final class PeerUid {
  }
  @Override
    return new PeerUid(android.os.Process.myUid());

  PeerUid(int uid) {
 * See the License for the specific language governing permissions and

    return "PeerUid{" + uid + '}';
  public static PeerUid forCurrentProcess() {

   */
  @Override
  private final int uid;
  public int hashCode() {
 * {@link io.grpc.Context}
   *
   * Returns this peer's Android/Linux uid.

    return uid == otherPeerUid.uid;
 * Unless required by applicable law or agreed to in writing, software
  /** Constructs a new instance. Intentionally non-public to prevent misuse. */
/*

 *
  public boolean equals(Object otherObj) {
 *
      return false;
 * <p>The actual integer uid is intentionally not exposed to prevent misuse. If you want the uid for
  int getUid() {
 * Licensed under the Apache License, Version 2.0 (the "License");
 * You may obtain a copy of the License at

import io.grpc.ExperimentalApi;
/**
  }
    return uid;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *

  /**
    if (otherObj == null || getClass() != otherObj.getClass()) {
  }
  /** Returns an identifier for the current process. */
 * <p>Use {@link PeerUids#REMOTE_PEER} to obtain the client's {@link PeerUid} from the server's
 * methods of {@link PeerUids} instead (or propose a new one).
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")
  }
package io.grpc.binder;
    }
      return true;
 * distributed under the License is distributed on an "AS IS" BASIS,
    return Integer.valueOf(uid).hashCode();
  public String toString() {
    }
}
    PeerUid otherPeerUid = (PeerUid) otherObj;
    this.uid = uid;
 */
 *

 * access control, consider one of the existing {@link SecurityPolicies} instead (or propose a new
  }
  @Override
    if (this == otherObj) {
 * limitations under the License.
  }
 * you may not use this file except in compliance with the License.
 */

 * Identifies a gRPC/binder client or server by Android/Linux UID
 *     http://www.apache.org/licenses/LICENSE-2.0
