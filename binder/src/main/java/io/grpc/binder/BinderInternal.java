
/** Helper class to expose IBinderReceiver methods for legacy internal builders. */
import io.grpc.Internal;
@Internal
  }
   * Creates a {@link BinderTransportSecurity.ServerPolicyChecker} from a {@link
 * Unless required by applicable law or agreed to in writing, software
 */
}
  public static void setIBinder(IBinderReceiver receiver, IBinder binder) {
/*
    return securityPolicy::checkAuthorizationForServiceAsync;
 * Copyright 2022 The gRPC Authors
   */
  }
    receiver.set(binder);
      ServerSecurityPolicy securityPolicy) {
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.binder;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /**
 *
  /** Sets the receiver's {@link IBinder} using {@link IBinderReceiver#set(IBinder)}. */
  public static BinderTransportSecurity.ServerPolicyChecker createPolicyChecker(
 * You may obtain a copy of the License at
 * See the License for the specific language governing permissions and

 * limitations under the License.
   * causing hard dependencies on a specific class.

 *

import io.grpc.binder.internal.BinderTransportSecurity;
   * ServerSecurityPolicy}. This exposes to callers an interface to check security policies without
 * distributed under the License is distributed on an "AS IS" BASIS,
 *     http://www.apache.org/licenses/LICENSE-2.0
 * you may not use this file except in compliance with the License.
import android.os.IBinder;
public class BinderInternal {

 *
