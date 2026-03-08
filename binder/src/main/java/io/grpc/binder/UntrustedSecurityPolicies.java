 * limitations under the License.
  /**
 *

        return Status.OK;
/*
   * if they intend to expose a service to all applications on device. Clients should only use this
 * You may obtain a copy of the License at
import io.grpc.ExperimentalApi;
 * you may not use this file except in compliance with the License.
  public static SecurityPolicy untrustedPublic() {
  private UntrustedSecurityPolicies() {}
  }
 */
package io.grpc.binder;
import io.grpc.Status;
}
@CheckReturnValue
 * Copyright 2021 The gRPC Authors
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
      public Status checkAuthorization(int uid) {


import com.google.errorprone.annotations.CheckReturnValue;
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")
   * policy if they don't need to trust the application they're connecting to.
 *
      }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
public final class UntrustedSecurityPolicies {
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
/** Static factory methods for creating untrusted security policies. */
      @Override
   * Return a security policy which allows any peer on device. Servers should only use this policy
    return new SecurityPolicy() {
 * Unless required by applicable law or agreed to in writing, software
   */


    };
