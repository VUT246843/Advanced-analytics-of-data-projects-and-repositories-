  public static final Context.Key<PeerUid> REMOTE_PEER = Context.key("remote-peer");
 */
/** Static methods that operate on {@link PeerUid}. */
  public static String getNameForUid(PackageManager packageManager, PeerUid who) {
        PeerUid client =
import javax.annotation.Nullable;
   * Don't depend on package names for security -- use {@link SecurityPolicies} instead.
   * #REMOTE_PEER}.
   * UserHandle#getUserHandleForUid}.
   * Retrieves the "official name" associated with this uid, as specified by {@link
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
}

  public static UserHandle getUserHandleForUid(PeerUid who) {
  }
      public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
   *
   */
  /**
   * <p>The returned interceptor only works with the Android Binder transport. If installed
  }
package io.grpc.binder;
  /**
   * #newPeerIdentifyingServerInterceptor} must be attached to the service. Note that the Context
  /**
   * <p><em>WARNING</em>: Apps installed from untrusted sources can set any package name they want.
  public static String[] getInsecurePackagesForUid(PackageManager packageManager, PeerUid who) {
import io.grpc.binder.internal.BinderTransport;
        return Contexts.interceptCall(context.withValue(REMOTE_PEER, client), call, headers, next);
import android.os.UserHandle;
  private PeerUids() {}
 * Unless required by applicable law or agreed to in writing, software
import static com.google.common.base.Preconditions.checkNotNull;
import io.grpc.ServerInterceptor;
   */
    };
        Context context = Context.current();
   * processing.
   */
import io.grpc.Metadata;
import io.grpc.Context;
 *
   * elsewhere, all intercepted requests will fail without ever reaching application-layer
 * limitations under the License.
import io.grpc.ServerCall;
import io.grpc.ServerCallHandler;
public final class PeerUids {
            new PeerUid(
                    call.getAttributes().get(BinderTransport.REMOTE_UID),
  public static ServerInterceptor newPeerIdentifyingServerInterceptor() {
    return packageManager.getPackagesForUid(who.getUid());
 *     http://www.apache.org/licenses/LICENSE-2.0
  @RequiresApi(api = VERSION_CODES.N)
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at

    return new ServerInterceptor() {
   *
 * Licensed under the Apache License, Version 2.0 (the "License");


  }
import android.os.Build.VERSION_CODES;
import android.content.pm.PackageManager;
   * Creates an interceptor that exposes the client's identity in the {@link Context} under {@link
   * The client's authentic identity will be stored under this key in the server {@link Context}.
   * <p>In order for this key to be populated, the interceptor returned by {@link

  @Nullable
   * Retrieves the {@link UserHandle} associated with this uid according to {@link

import io.grpc.ExperimentalApi;
   * PackageManager#getPackagesForUid(int)}.
   */
 * Copyright 2023 The gRPC Authors
                    "Expected BinderTransport attribute REMOTE_UID was missing. Is this "

    return UserHandle.getUserHandleForUid(who.getUid());
  /**
                checkNotNull(
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/8022")

import androidx.annotation.RequiresApi;
   * Returns package names associated with the given peer's uid according to {@link
   * PackageManager#getNameForUid(int)}.
 *
    return packageManager.getNameForUid(who.getUid());
   *
import io.grpc.Contexts;
 *
                        + "interceptor installed on an unsupported type of Server?"));
   * threads.
      }

          ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
   * must be propagated correctly across threads for this key to be populated when read from other
      @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
  }
  /**
/*
