   * @return the created {@code AltsContext}
  }
  /**
        return SecurityLevel.SECURITY_NONE;


  /** SecurityLevel of the ALTS channel. */
 *
  private final AltsInternalContext wrapped;
  }
  public String getLocalServiceAccount() {
   *
   *
    return wrapped.getPeerServiceAccount();
   * Get local service account.
    INTEGRITY_AND_PRIVACY,
  AltsContext(AltsInternalContext wrapped) {
   */
 * Unless required by applicable law or agreed to in writing, software
        return SecurityLevel.INTEGRITY_ONLY;
   * @param peerServiceAccount the peer service account of the to be created {@code AltsContext}
  /**
    }
      case INTEGRITY_AND_PRIVACY:


import io.grpc.alts.internal.HandshakerResult;
   */
import io.grpc.alts.internal.Identity;
  }
package io.grpc.alts;
  public enum SecurityLevel {
    this.wrapped = wrapped;
   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        return SecurityLevel.INTEGRITY_AND_PRIVACY;
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
      case INTEGRITY_ONLY:
        return SecurityLevel.UNKNOWN;
 * See the License for the specific language governing permissions and

   * @return the context's security level.
  }
    UNKNOWN,
    SECURITY_NONE,
  }
    return new AltsContext(new AltsInternalContext(HandshakerResult.newBuilder()
      case SECURITY_NONE:
public final class AltsContext {
      String localServiceAccount) {
  public static AltsContext createTestInstance(String peerServiceAccount,
        .setPeerIdentity(Identity.newBuilder().setServiceAccount(peerServiceAccount).build())
   *
   * Creates an {@code AltsContext} for testing purposes.
 * limitations under the License.
}

@ExperimentalApi("https://github.com/grpc/grpc-java/issues/7864")
 *     http://www.apache.org/licenses/LICENSE-2.0

        .build()));
 */
   * @param localServiceAccount the local service account of the to be created {@code AltsContext}
import io.grpc.alts.internal.AltsInternalContext;
  public String getPeerServiceAccount() {
  /**
   * Get security level.
 * You may obtain a copy of the License at
  }
        .setLocalIdentity(Identity.newBuilder().setServiceAccount(localServiceAccount).build())
    INTEGRITY_ONLY,
 * Copyright 2018 The gRPC Authors
import io.grpc.ExperimentalApi;
    return wrapped.getLocalServiceAccount();

  /**
   */
   * Get peer service account.
 * distributed under the License is distributed on an "AS IS" BASIS,
    switch (wrapped.getSecurityLevel()) {

 *
      default:

   * @return the context's peer service account.
  public SecurityLevel getSecurityLevel() {
 * you may not use this file except in compliance with the License.
   * @return the context's local service account.
/** {@code AltsContext} contains security-related information on the ALTS channel. */
/*
