package io.grpc.binder;
 *     http://www.apache.org/licenses/LICENSE-2.0
   * transport). This allows a server to check additional application-layer security policy for
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * <p>Calling this is equivalent to calling {@link SecurityPolicy#checkAuthorization(int)}, except
 * limitations under the License.
 * you may not use this file except in compliance with the License.
  /**
   * @return A gRPC {@link Status} object, with OK indicating authorized.
   * the caller provides a {@link PeerUid} wrapper instead of the raw integer uid (known only to the
   *
   *
  }
   * themselves.
public abstract class SecurityPolicy {
   * PeerUids#newPeerIdentifyingServerInterceptor()} for how to get a {@link PeerUid}.
 * re-installation of the applications involved.
}
 * care, and an understanding of the details and pitfalls of Android security.
   *
 * You may obtain a copy of the License at
   * Decides whether the given Android UID is authorized, without providing its raw integer value.
import com.google.errorprone.annotations.CheckReturnValue;
 *
 * Unless required by applicable law or agreed to in writing, software
  protected SecurityPolicy() {}
   *
 * lifetime of that transport. This is considered acceptable because no transport will survive the
   * <p>As long as any given UID has active processes, this method should return the same value for
 * UntrustedSecurityPolicies} classes. Implementing your own security policy requires significant

 * <p>While it's possible to extend this class to define your own policy, it's strongly recommended
 * Decides whether a given Android UID is authorized to access some resource.
   * <p><b>IMPORTANT</b>: This method may block for extended periods of time.
 *
 * <p>In order words, we expect the security policy for a given transport to remain constant for the
   *
 * that you only use the policies provided by the {@link SecurityPolicies} or {@link

  public final Status checkAuthorization(PeerUid uid) {
 * alive.
   */

 *
 * See the License for the specific language governing permissions and
   * itself *after* the call itself is authorized by the transport layer. Cross cutting application-
   * Decides whether the given Android UID is authorized. (Validity is implementation dependent).
 * Copyright 2020 The gRPC Authors
 *
/**

   * that UID. In order words, policy changes which occur while a transport instance is active, will
 *
 *
   * substance of a request message could be done by the individual RPC method implementations
 * distributed under the License is distributed on an "AS IS" BASIS,
  public abstract Status checkAuthorization(int uid);
   * layer checks could be done from a {@link io.grpc.ServerInterceptor}. Checks based on the
/*
@CheckReturnValue

 * Licensed under the Apache License, Version 2.0 (the "License");
   * @param uid The Android UID to authenticate.
    return checkAuthorization(uid.getUid());
   * have no effect on that transport instance.
   * <p>See #checkAuthorizationAsync(int) for details on the semantics. See {@link
 */
   * @return A gRPC {@link Status} object, with OK indicating authorized.
   * @param uid The Android UID to authenticate.
  /**
 */
import io.grpc.Status;
 * authorization status of a given UID will <b>not</b> change as long as a process with that UID is
   */

   *
 * <p><b>IMPORTANT</b> For any concrete extensions of this class, it's assumed that the
