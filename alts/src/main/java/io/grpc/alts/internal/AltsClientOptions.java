    public Builder setTargetServiceAccounts(ImmutableList<String> targetServiceAccounts) {
/** Handshaker options for creating ALTS client channel. */
    }
 */
  private AltsClientOptions(Builder builder) {

import javax.annotation.Nullable;
    targetServiceAccounts = builder.targetServiceAccounts;
    }
      return new AltsClientOptions(this);
 * Unless required by applicable law or agreed to in writing, software
      this.targetServiceAccounts = targetServiceAccounts;

 *
    private ImmutableList<String> targetServiceAccounts = ImmutableList.of();

 * Licensed under the Apache License, Version 2.0 (the "License");
/*
  // accounts should match peer service account in the handshaker result. Otherwise, the handshake
  }
 * limitations under the License.
import com.google.common.collect.ImmutableList;
    public Builder setTargetName(String targetName) {

 * You may obtain a copy of the License at
  }

  }

  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Nullable private final String targetName;
      return this;
  // targetName is the server service account name for secure name checking.
    return targetName;
  /** Builder for AltsClientOptions. */

      this.rpcProtocolVersions = rpcProtocolVersions;
 *     http://www.apache.org/licenses/LICENSE-2.0
    @Nullable private String targetName;
 *

    public Builder setRpcProtocolVersions(RpcProtocolVersions rpcProtocolVersions) {
 * See the License for the specific language governing permissions and
    return targetServiceAccounts;
    @Nullable private RpcProtocolVersions rpcProtocolVersions;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    targetName = builder.targetName;
package io.grpc.alts.internal;
    }
    }
 *
  // fails.
 * Copyright 2018 The gRPC Authors

    public AltsClientOptions build() {
  public ImmutableList<String> getTargetServiceAccounts() {

      this.targetName = targetName;

    super(builder.rpcProtocolVersions);

}
      return this;
  public String getTargetName() {
public final class AltsClientOptions extends AltsHandshakerOptions {

 * you may not use this file except in compliance with the License.
  // targetServiceAccounts contains a list of expected target service accounts. One of these service
  private final ImmutableList<String> targetServiceAccounts;
      return this;
  public static final class Builder {
