   *     after locks are released
  /**
public interface ManagedClientTransport extends ClientTransport {
 * {@link Listener#transportTerminated}.
   * Starts transport. This method may only be called once.

 */
 * Unless required by applicable law or agreed to in writing, software
 */
     * called.
     * @param s the reason for the shutdown.
 *
 *

 * You may obtain a copy of the License at
     * The transport is ready to accept traffic, because the connection is established.  This is
 *     http://www.apache.org/licenses/LICENSE-2.0
     */
import javax.annotation.concurrent.ThreadSafe;
     *
   */
   * Initiates a forceful shutdown in which preexisting and new calls are closed. Existing calls
    void transportReady();
     */
 * A {@link ClientTransport} that has life-cycle management.
import javax.annotation.Nullable;
     * either been closed or transferred off this transport. This transport may still be able to
import io.grpc.Attributes;

    /**
   * should be closed with the provided {@code reason}.
     *
     * process {@link #newStream} as long as it doesn't own the new streams.
     */
 * <p>{@link #start} must be the first method call to this interface and return before calling other
   * Receives notifications for the transport life-cycle events. Implementation does not need to be
/*
 * Copyright 2016 The gRPC Authors
 * you may not use this file except in compliance with the License.
@ThreadSafe
     * operation.  It is possible that this method is called without {@link #shutdown} being called.

/**
import io.grpc.Status;
     *
}
  @CheckReturnValue
     * Called whenever the transport's in-use state has changed. A transport is in-use when it has
     * @param e the disconnect error.
   * Initiates an orderly shutdown of the transport.  Existing streams continue, but the transport
   * @param listener non-{@code null} listener of transport events
 * methods.
    /**
     * <p>Streams created before this milestone are not guaranteed to function.
   * @return a {@link Runnable} that is executed after-the-fact by the original caller, typically
     */
     * <p>This is called exactly once, and must be called prior to {@link #transportTerminated}.
     * Attributes.
     * streams may continue, and the transport may still be able to process {@link #newStream} as
     * called at most once.

  /**
 * See the License for the specific language governing permissions and
  /**
     * <p>This is called exactly once, and must be called after {@link #transportShutdown} has been
     * long as it doesn't own the new streams. Shutdown could have been caused by an error or normal
  interface Listener {
   */

    void transportShutdown(Status s, DisconnectError e);
  /**
  void shutdown(Status reason);
 * <p>Typically the transport owns the streams it creates through {@link #newStream}, while some
   * thread-safe, so notifications must be properly synchronized externally.
    void transportInUse(boolean inUse);
     * Called just before {@link #transportReady} to allow direct modification of transport
     * The transport is shutting down. This transport will stop owning new streams, but existing
 *
    default Attributes filterTransport(Attributes attributes) {
   * which case they may succeed).  This method may only be called once.
    void transportTerminated();

 * limitations under the License.
   */
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
   *

   */
   *

 * contract defined by {@link #shutdown}, {@link Listener#transportShutdown} and

   * will not own any new streams.  New streams will either fail (once
  }
     */
      return attributes;
    /**
    }
 * implementations may transfer the streams to somewhere else. Either way they must conform to the
  Runnable start(Listener listener);
  @Nullable
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     *
 *
    /**
     * The transport completed shutting down. All resources have been released. All streams have
   * {@link Listener#transportShutdown} callback called), or be transferred off this transport (in
  void shutdownNow(Status reason);

import com.google.errorprone.annotations.CheckReturnValue;
 * distributed under the License is distributed on an "AS IS" BASIS,
   * <p>This method and the returned {@code Runnable} should not throw any exceptions.
package io.grpc.internal;
    /**
     * at least one stream.
