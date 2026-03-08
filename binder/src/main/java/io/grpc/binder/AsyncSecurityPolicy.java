   */
   * <p>See #checkAuthorizationAsync(int) for details on the semantics. See {@link
   * PeerUids#newPeerIdentifyingServerInterceptor()} for how to get a {@link PeerUid}.
   * Decides whether the given Android UID is authorized. (Validity is implementation dependent).
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/10566")
  /**
 * Decides whether a given Android UID is authorized to access some resource.
    } catch (CancellationException e) {
   *
   * that UID. In order words, policy changes which occur while a transport instance is active, will
      return Status.fromThrowable(e);
import io.grpc.ExperimentalApi;
   *     authorized.
  }
   *     {@link SecurityPolicy} directly for quick, synchronous implementations.
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
 */
import java.util.concurrent.ExecutionException;
/**
 * You may obtain a copy of the License at
   * themselves.
   * transport). This allows a server to check additional application-layer security policy for

/*
      return Status.CANCELLED.withCause(e);
 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
      Thread.currentThread().interrupt(); // re-set the current thread's interruption state
  @Override
import com.google.common.util.concurrent.ListenableFuture;
  @Deprecated
 *
 * Unless required by applicable law or agreed to in writing, software
   * <p>Calling this is equivalent to calling {@link SecurityPolicy#checkAuthorization(int)}, except
      return checkAuthorizationAsync(uid).get();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   *
import java.util.concurrent.CancellationException;
 * implementations of authorization logic that involves slow or asynchronous calls without
   * @param uid The Android UID to authenticate.
   * @return A gRPC {@link Status} object, with OK indicating authorized.
      return Status.CANCELLED.withCause(e);
    } catch (InterruptedException e) {
 * Copyright 2023 The gRPC Authors
   * have no effect on that transport instance.
    return checkAuthorizationAsync(uid.getUid());
 * you may not use this file except in compliance with the License.
   */
import com.google.errorprone.annotations.CheckReturnValue;
   * Decides whether the given Android UID is authorized, without providing its raw integer value.

   * @deprecated Prefer {@link #checkAuthorizationAsync(int)} for async or slow calls or subclass
 * necessarily blocking the calling thread.
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  public abstract ListenableFuture<Status> checkAuthorizationAsync(int uid);
   *
   * @param uid The Android UID to authenticate.
    try {
 * limitations under the License.
   * @return A {@link ListenableFuture} for a gRPC {@link Status} object, with OK indicating

 *

   * substance of a request message could be done by the individual RPC method implementations
   * layer checks could be done from a {@link io.grpc.ServerInterceptor}. Checks based on the
 *
   * the caller provides a {@link PeerUid} wrapper instead of the raw integer uid (known only to the
}
@CheckReturnValue
public abstract class AsyncSecurityPolicy extends SecurityPolicy {
 * See the License for the specific language governing permissions and
   */
   *
 * @see SecurityPolicy
   *
 *
   * itself *after* the call itself is authorized by the transport layer. Cross cutting application-
  public final Status checkAuthorization(int uid) {
  public final ListenableFuture<Status> checkAuthorizationAsync(PeerUid uid) {
package io.grpc.binder;
    } catch (ExecutionException e) {
 * <p>This class provides the asynchronous version of {@link SecurityPolicy}, allowing
 */
 *

    }

import io.grpc.Status;
   * <p>As long as any given UID has active processes, this method should return the same value for
