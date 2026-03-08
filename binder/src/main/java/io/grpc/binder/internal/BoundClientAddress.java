 *
 * distributed under the License is distributed on an "AS IS" BASIS,
/** An address to represent a binding from a remote client. */
  private static final long serialVersionUID = 0L;
/*
@Internal
    return "BoundClientAddress[" + uid + "]";
  }
    if (obj instanceof BoundClientAddress) {

 * Unless required by applicable law or agreed to in writing, software
  }
    return false;
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
}
 * You may obtain a copy of the License at
 *     http://www.apache.org/licenses/LICENSE-2.0
  }


 *
  public int hashCode() {
  @Override
 */
  }
 * See the License for the specific language governing permissions and

  private final int uid;
 *


    this.uid = uid;
      BoundClientAddress that = (BoundClientAddress) obj;
 * limitations under the License.
  public BoundClientAddress(int uid) {
 * you may not use this file except in compliance with the License.

  public String toString() {

  /** The UID of the address. For incoming binder transactions, this is all the info we have. */
 * Copyright 2020 The gRPC Authors
  public boolean equals(Object obj) {
    }
    return uid;
import java.net.SocketAddress;
package io.grpc.binder.internal;
  @Override
import io.grpc.Internal;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
public final class BoundClientAddress extends SocketAddress {

      return uid == that.uid;
