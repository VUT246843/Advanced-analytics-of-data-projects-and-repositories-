


 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
      return Status.OK;
      return Status.PERMISSION_DENIED.withDescription("Peer ALTS AuthContext not found");
   */
      ServerCall<?, ?> call, Collection<String> expectedServiceAccounts) {
}
        "Client " + altsContext.getPeerServiceAccount() + " is not authorized");
public final class AuthorizationUtil {
package io.grpc.alts;
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.alts.internal.AltsProtocolNegotiator;
 * limitations under the License.
   * Given a server call, performs client authorization check, i.e., checks if the client service
 */
    }
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.Status;
/*
  private AuthorizationUtil() {}
    }
/** Utility class for ALTS client authorization. */
import io.grpc.alts.internal.AltsInternalContext;
    AltsInternalContext altsContext =
        (AltsInternalContext) call.getAttributes().get(AltsProtocolNegotiator.AUTH_CONTEXT_KEY);
import io.grpc.ServerCall;
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    if (altsContext == null) {
  }

 *
 *

  /**
  public static Status clientAuthorizationCheck(
 * Copyright 2019 The gRPC Authors
   * account matches one of the expected service accounts. It returns OK if client is authorized and
import java.util.Collection;
 * distributed under the License is distributed on an "AS IS" BASIS,
    if (expectedServiceAccounts.contains(altsContext.getPeerServiceAccount())) {
 * You may obtain a copy of the License at
    return Status.PERMISSION_DENIED.withDescription(
   * an error otherwise.
 *
