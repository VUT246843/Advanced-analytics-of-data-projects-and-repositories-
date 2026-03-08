 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  private final ManagedClientTransport.Listener listener;
      return;

   * followed by a call to notifyShutdown.
  }
  /** null iff !transportShutdown. */
    listener.transportShutdown(s, disconnectError);
  public Attributes filterAttributes(Attributes attributes) {


import io.grpc.Attributes;
package io.grpc.netty;
  }
      return;
    this.listener = listener;
    transportInUse = inUse;
    if (transportReady || transportShutdown) {
    notifyShutdown(s, disconnectError);
 *
   */
    listener.transportTerminated();
  public void notifyInUse(boolean inUse) {
  public void notifyGracefulShutdown(Status s, DisconnectError disconnectError) {
  public Status getShutdownStatus() {
}
  }
  }
 * limitations under the License.
  public ClientTransportLifecycleManager(ManagedClientTransport.Listener listener) {
  }
 *
 * See the License for the specific language governing permissions and
    }
    if (shutdownStatus != null) {
    }
 * Copyright 2016 The gRPC Authors
import io.grpc.internal.ManagedClientTransport;
/*


 * you may not use this file except in compliance with the License.

    shutdownStatus = s;
    }
final class ClientTransportLifecycleManager {
    transportShutdown = true;
    if (transportShutdown) {
import com.google.errorprone.annotations.CanIgnoreReturnValue;
  /** Returns {@code true} if was the first shutdown. */
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
    listener.transportInUse(inUse);
  /** null iff !transportShutdown. */
  private boolean transportReady;
  /**
      return attributes;
  public boolean notifyShutdown(Status s, DisconnectError disconnectError) {
    notifyGracefulShutdown(s, disconnectError);
    return true;
 * You may obtain a copy of the License at
    transportReady = true;
 */
  }
    if (transportTerminated) {


  private boolean transportTerminated;

  @CanIgnoreReturnValue

    if (transportReady || transportShutdown) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    return listener.filterTransport(attributes);

 * Unless required by applicable law or agreed to in writing, software
      return false;
    listener.transportReady();
/** Maintainer of transport lifecycle status. */
  private boolean transportInUse;
  private Status shutdownStatus;
  public void notifyTerminated(Status s, DisconnectError disconnectError) {
   * Marks transport as shutdown, but does not set the error status. This must eventually be
  }
import io.grpc.Status;
import io.grpc.internal.DisconnectError;
      return;
      return;
    if (inUse == transportInUse) {
 *
    }
  public void notifyReady() {
 * distributed under the License is distributed on an "AS IS" BASIS,
    return shutdownStatus;
  private boolean transportShutdown;
    transportTerminated = true;
    }
    }
