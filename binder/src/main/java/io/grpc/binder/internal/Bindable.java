   * <p>Subsequent calls to {@link #bind()} (or this method) will have no effect.
import android.content.pm.ServiceInfo;
   * <p>Observers will be notified with reason code {@code CANCELLED}.
   *
  ServiceInfo getConnectedServiceInfo() throws StatusException;
 * limitations under the License.


 * You may obtain a copy of the License at
   *
   * @throws StatusException UNIMPLEMENTED if the connected service isn't found (an {@link
  @AnyThread
     * We've disconnected from (or failed to bind to) the service. This will only be called once,
   *
  }
  @AnyThread
   *
import io.grpc.Status;
  /**
   * to.
   *
   * Observer#onBound(IBinder)} but can be used to learn about the service you actually connected
    @MainThread
 * Unless required by applicable law or agreed to in writing, software
   *
   */


   * method returns.
    void onUnbound(Status reason);
   * Service can change between the time this method returns and the time you actually bind/connect
   */
    @MainThread

 *
     *
   *
    /**
   * <p>Can only be called after {@link Observer#onBound}.
   */
   */
interface Bindable {
import android.os.IBinder;
  /**
import androidx.annotation.AnyThread;
/** An interface for managing a {@code Binder} connection. */
 *
 */
 * Copyright 2020 The gRPC Authors
   * before giving them a chance to run. However, note that the identity/existence of the resolved
  void unbind();
   * Fetches details about the remote Service from PackageManager without binding to it.
   * Asks PackageManager for details about the remote Service we *actually* connected to.
     * after which no other calls will be made (but see note on threading above).
   * Callbacks from this class.
package io.grpc.binder.internal;
 * you may not use this file except in compliance with the License.
/*
   *     Observer#onUnbound} callback has likely already happened or is on its way!)
import io.grpc.StatusException;

}
     */
 * See the License for the specific language governing permissions and
  @AnyThread
  @AnyThread
  /**
   * <p>Compare with {@link #resolve()}, which reports which service would be selected as of now but
   *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /**
   * *without* connecting.

   * to it. For example, suppose the target package gets uninstalled or upgraded right after this
 * Licensed under the Apache License, Version 2.0 (the "License");
   * <p>Resolving an untrusted address before binding to it lets you screen out problematic servers
   * <p>Calling this multiple times or after {@link #unbind()} has no effect.
 *
import androidx.annotation.MainThread;
   */
   *

  void bind();
    void onBound(IBinder binder);

  interface Observer {
   * <p>Methods will be called at most once, and always on the application's main thread.
     * @param reason why the connection failed or couldn't be established in the first place
    /** We're now bound to the service. Only called once, and only if the binding succeeded. */
 * distributed under the License is distributed on an "AS IS" BASIS,
   * Attempt to bind with the remote service.
   * Unbind from the remote service if connected.
  ServiceInfo resolve() throws StatusException;
  /**
   * @throws IllegalStateException if {@link Observer#onBound} has not "happened-before" this call
 *     http://www.apache.org/licenses/LICENSE-2.0

   * <p>Compare with {@link #getConnectedServiceInfo()}, which can only be called after {@link
