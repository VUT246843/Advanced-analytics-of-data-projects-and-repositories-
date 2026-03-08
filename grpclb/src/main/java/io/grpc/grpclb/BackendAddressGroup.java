
    this.token = token;

  EquivalentAddressGroup getAddresses() {
  }

  @Nullable
package io.grpc.grpclb;
      buffer.append("(").append(token).append(")");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  String getToken() {
    return buffer.toString();
 */
import static com.google.common.base.Preconditions.checkNotNull;
 * you may not use this file except in compliance with the License.
  }
 *
 * limitations under the License.
    return addresses;

    // This is printed in logs.  Be concise.
  }
import javax.annotation.Nullable;
  public String toString() {
  private final String token;
 * Unless required by applicable law or agreed to in writing, software
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Nullable
/*
 * Copyright 2017 The gRPC Authors
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
final class BackendAddressGroup {
    if (token != null) {
    this.addresses = checkNotNull(addresses, "addresses");
}

import io.grpc.EquivalentAddressGroup;
 *
 * Licensed under the Apache License, Version 2.0 (the "License");

    }
 * You may obtain a copy of the License at

    StringBuilder buffer = new StringBuilder();
  private final EquivalentAddressGroup addresses;
  }
 *
    return token;
  BackendAddressGroup(EquivalentAddressGroup addresses, @Nullable String token) {
    buffer.append(addresses);
