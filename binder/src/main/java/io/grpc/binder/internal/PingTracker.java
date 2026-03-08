package io.grpc.binder.internal;
import com.google.errorprone.annotations.concurrent.GuardedBy;
    }

 * Licensed under the Apache License, Version 2.0 (the "License");
    try {
  private Ping pendingPing;
      if (!done) {
    if (pendingPing != null && pendingPing.id == id) {
 * limitations under the License.
 * See the License for the specific language governing permissions and
    }
      pendingPing.fail(se.getStatus());
/**
      this.id = id;
final class PingTracker {

import io.grpc.StatusException;
      if (!done) {
  }
     * with the same ID (assuming the ping succeeds).

 *
  synchronized void onPingResponse(int id) {
 *
      pendingPing = null;
import javax.annotation.Nullable;
}
    }
  /**
    pendingPing = new Ping(callback, executor, nextPingId++);

   * @param callback The callback to report the ping result on.
    /**
 * ping at a time, since that's all gRPC appears to need.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     */
  @GuardedBy("this")
 * Unless required by applicable law or agreed to in writing, software
        executor.execute(() -> callback.onFailure(status));
  @GuardedBy("this")
   */

    private final int id;
    }
    Ping(PingCallback callback, Executor executor, int id) {
    @GuardedBy("this")

   *

  interface PingSender {
  }
  synchronized void startPing(PingCallback callback, Executor executor) {
import com.google.common.base.Ticker;
   *     <p>Note that only one ping callback will be active at a time.
      pendingPing = null;
        executor.execute(() -> callback.onSuccess(ticker.read() - startTimeNanos));
    private final long startTimeNanos;
      this.executor = executor;

        done = true;
import io.grpc.internal.ClientTransport.PingCallback;
    }
    this.ticker = ticker;
    private synchronized void success() {


    private final Executor executor;
 */
  /** Callback when a ping response with the given ID is received. */
   * <p>See also {@link ClientTransport#ping}.
/*

    } catch (StatusException se) {
  private final class Ping {
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
   *
  private int nextPingId;
  @Nullable
 * Tracks an ongoing ping request for a client-side binder transport. We only handle a single active
      pingSender.sendPing(pendingPing.id);
 *     http://www.apache.org/licenses/LICENSE-2.0
      }
      pendingPing.success();
import io.grpc.Status;
    private synchronized void fail(Status status) {

import java.util.concurrent.Executor;
    private boolean done;
    void sendPing(int id) throws StatusException;
   * Start a ping.
      this.startTimeNanos = ticker.read();
 * Copyright 2020 The gRPC Authors
      this.callback = callback;

  }

    private final PingCallback callback;
  }
        done = true;
  }
  PingTracker(Ticker ticker, PingSender pingSender) {

   * @param executor An executor to call callbacks on.
      }
     * Send a ping to the remote endpoint. We expect a subsequent call to {@link #onPingResponse}
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
  private final PingSender pingSender;
    this.pingSender = pingSender;
 */
  private final Ticker ticker;
