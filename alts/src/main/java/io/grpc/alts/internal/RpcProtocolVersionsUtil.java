        this.result = result;
    boolean getResult() {
 * You may obtain a copy of the License at
import com.google.common.annotations.VisibleForTesting;
      }
    if (isGreaterThanOrEqualTo(localVersions.getMaxRpcVersion(), peerVersions.getMaxRpcVersion())) {
    return RPC_PROTOCOL_VERSIONS;
      public Builder setHighestCommonVersion(Version highestCommonVersion) {
    @Nullable private final Version highestCommonVersion;
      }
                  .setMajor(MAX_RPC_VERSION_MAJOR)
    private RpcVersionsCheckResult(Builder builder) {

          .setMaxRpcVersion(
                  .setMajor(MIN_RPC_VERSION_MAJOR)

  /** Returns default Rpc Protocol Versions. */
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

   * and null otherwise.

public final class RpcProtocolVersionsUtil {
                  .build())
      return highestCommonVersion;
  private static final RpcProtocolVersions RPC_PROTOCOL_VERSIONS =
  }
}
    return new RpcVersionsCheckResult.Builder().setResult(false).build();
    static final class Builder {
 * limitations under the License.
    Version maxCommonVersion;
    } else {
              RpcProtocolVersions.Version.newBuilder()

      public Builder setResult(boolean result) {
  @VisibleForTesting
  static boolean isGreaterThanOrEqualTo(Version first, Version second) {

   */
 * Copyright 2018 The gRPC Authors
        return this;
    }
      highestCommonVersion = builder.highestCommonVersion;
   * highest common version if there exists a common Rpc Protocol Version to use, and returns false
    }
    Version getHighestCommonVersion() {
    if ((first.getMajor() > second.getMajor())
      maxCommonVersion = peerVersions.getMaxRpcVersion();
 * distributed under the License is distributed on an "AS IS" BASIS,


    // minCommonVersion is MAX(local.min, peer.min)

package io.grpc.alts.internal;
  private static final int MAX_RPC_VERSION_MAJOR = 2;
      maxCommonVersion = localVersions.getMaxRpcVersion();
    // maxCommonVersion is MIN(local.max, peer.max)
      RpcProtocolVersions.newBuilder()
      return true;
  static RpcVersionsCheckResult checkRpcProtocolVersions(
  private static final int MAX_RPC_VERSION_MINOR = 1;
      public RpcVersionsCheckResult build() {

    return false;
 * Unless required by applicable law or agreed to in writing, software
 *
      result = builder.result;
    }
    }
  }
  static final class RpcVersionsCheckResult {
    } else {

 *
  /**
  private static final int MIN_RPC_VERSION_MINOR = 1;
 *
          .build();
      @Nullable private Version highestCommonVersion = null;
 *     http://www.apache.org/licenses/LICENSE-2.0
        this.highestCommonVersion = highestCommonVersion;
          .setResult(true)
        return this;
    }
      return new RpcVersionsCheckResult.Builder()
  private static final int MIN_RPC_VERSION_MAJOR = 2;
      RpcProtocolVersions localVersions, RpcProtocolVersions peerVersions) {
        return new RpcVersionsCheckResult(this);
      minCommonVersion = localVersions.getMinRpcVersion();
    }
      return result;


   * Performs check between local and peer Rpc Protocol Versions. This function returns true and the
    if (isGreaterThanOrEqualTo(localVersions.getMinRpcVersion(), peerVersions.getMinRpcVersion())) {
   */
      private boolean result;
   * false otherwise.
          .build();
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
/*
      }
 */
 * See the License for the specific language governing permissions and
  }
    private final boolean result;
    }
    Version minCommonVersion;
    if (isGreaterThanOrEqualTo(maxCommonVersion, minCommonVersion)) {
          .setMinRpcVersion(
/** Utility class for Rpc Protocol Versions. */
              RpcProtocolVersions.Version.newBuilder()
  public static RpcProtocolVersions getRpcProtocolVersions() {
                  .build())
                  .setMinor(MAX_RPC_VERSION_MINOR)
  /** Wrapper class that stores results of Rpc Protocol Versions check. */

  /**
    }
      minCommonVersion = peerVersions.getMinRpcVersion();
import io.grpc.alts.internal.RpcProtocolVersions.Version;

          .setHighestCommonVersion(maxCommonVersion)
        || (first.getMajor() == second.getMajor() && first.getMinor() >= second.getMinor())) {
                  .setMinor(MIN_RPC_VERSION_MINOR)
import javax.annotation.Nullable;
   * Returns true if first Rpc Protocol Version is greater than or equal to the second one. Returns
