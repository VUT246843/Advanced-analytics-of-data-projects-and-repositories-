            .putAllPeerAttributes(result.getPeerIdentity().getAttributesMap())
  public static AltsInternalContext getDefaultInstance() {
 *
  }
 * Unless required by applicable law or agreed to in writing, software
  }
   *
/*
    return new AltsInternalContext(HandshakerResult.newBuilder().build());
   * @return the context's peer service account.
 *     http://www.apache.org/licenses/LICENSE-2.0
   */
  }
   * Get peer service account.
 * limitations under the License.
   *
 *


   * @return the context's security level.
 * You may obtain a copy of the License at

  public AltsInternalContext(HandshakerResult result) {
  }
            // TODO: Set security level based on the handshaker result.

  /**
            .setPeerServiceAccount(result.getPeerIdentity().getServiceAccount())
  /**
    return context.getPeerServiceAccount();
  public String getRecordProtocol() {
    return context.getPeerRpcVersions();
   */
  /** Create a new AltsInternalContext. */
            .setSecurityLevel(SecurityLevel.INTEGRITY_AND_PRIVACY)

   * Get peer attributes.
  public RpcProtocolVersions getPeerRpcVersions() {

  public String getLocalServiceAccount() {
            .setApplicationProtocol(result.getApplicationProtocol())
  }
 * Copyright 2018 The gRPC Authors
   * Get local service account.
   * @return the context's local service account.
 *
  public SecurityLevel getSecurityLevel() {
   * Get peer RPC versions.
  final AltsContext context;
import com.google.common.annotations.VisibleForTesting;
            .setLocalServiceAccount(result.getLocalIdentity().getServiceAccount())
    return context.getPeerAttributesMap();

  public Map<String, String> getPeerAttributes() {
   */

public final class AltsInternalContext {
   * Get application protocol.
  public String getPeerServiceAccount() {
  }
   *
   *
   * @return the context's peer RPC versions.
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.util.Map;
    return context.getSecurityLevel();

  }
    return context.getRecordProtocol();
 * Licensed under the Apache License, Version 2.0 (the "License");
/** AltsInternalContext contains security-related context information about an ALTs connection. */
            .setPeerRpcVersions(result.getPeerRpcVersions())
   * @return the context's peer attributes.
   */

}

  @VisibleForTesting
   * Get negotiated record protocol.
 * you may not use this file except in compliance with the License.
  public String getApplicationProtocol() {
    return context.getApplicationProtocol();
   */
 * See the License for the specific language governing permissions and
   * Get security level.
   * @return the context's negotiated record protocol.
   *
  /**
  }
   *

  }
  /**
   */
    return context.getLocalServiceAccount();
            .build();
   */
            .setRecordProtocol(result.getRecordProtocol())
    context =
package io.grpc.alts.internal;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
   *
  /**
   * @return the context's application protocol.
  /**
        AltsContext.newBuilder()
