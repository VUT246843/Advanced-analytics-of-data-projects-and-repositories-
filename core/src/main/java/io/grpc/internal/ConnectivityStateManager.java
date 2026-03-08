      executor.execute(callback);
    final Runnable callback;
      // Swap out callback list before calling them, because a callback may register new callbacks,
   */
    Listener stateChangeListener = new Listener(callback, executor);
      listeners.add(stateChangeListener);
    void runInExecutor() {
      listeners = new ArrayList<>();
  private static final class Listener {
   * Gets the current connectivity state of the channel. This method is threadsafe.
    if (stateCopy == null) {


    }

  ConnectivityState getState() {
   *
import javax.annotation.Nonnull;
    if (state != newState && state != ConnectivityState.SHUTDOWN) {
 * distributed under the License is distributed on an "AS IS" BASIS,

  void gotoState(@Nonnull ConnectivityState newState) {
    if (state != source) {

      throw new UnsupportedOperationException("Channel state API is not implemented");

        return;
final class ConnectivityStateManager {
    checkNotNull(source, "source");

 *     http://www.apache.org/licenses/LICENSE-2.0
  }
    checkNotNull(newState, "newState");
 * LoadBalancer.Helper#updateBalancingState} to update the state and run the {@link #gotoState}s.
      }
@NotThreadSafe
        listener.runInExecutor();
   * Connectivity state is changed to the specified value. Will trigger some notifications that have
    }
  }
    }
  /**
 * current state of the channel, for {@link ManagedChannel#notifyWhenStateChanged} to add
    }
 *
 * Manages connectivity states of the channel. Used for {@link ManagedChannel#getState} to read the
    ConnectivityState stateCopy = state;
 * you may not use this file except in compliance with the License.
  private volatile ConnectivityState state = ConnectivityState.IDLE;
      state = newState;
   */
import java.util.concurrent.Executor;
   */
 *
 * listeners to state change events, and for {@link io.grpc.LoadBalancer.Helper#updateBalancingState
 *
 * See the License for the specific language governing permissions and
      this.callback = callback;
/**
  private ArrayList<Listener> listeners = new ArrayList<>();
    Listener(Runnable callback, Executor executor) {

 */
      if (listeners.isEmpty()) {
      this.executor = executor;
import javax.annotation.concurrent.NotThreadSafe;
      stateChangeListener.runInExecutor();
    final Executor executor;
    checkNotNull(callback, "callback");
import io.grpc.ManagedChannel;
  void notifyWhenStateChanged(Runnable callback, Executor executor, ConnectivityState source) {
  /**
      ArrayList<Listener> savedListeners = listeners;
  }
/*

  }
package io.grpc.internal;
 * limitations under the License.
   * been registered earlier by {@link ManagedChannel#notifyWhenStateChanged}.
    return stateCopy;
  /**
   * Adds a listener for state change event.

 * Copyright 2016 The gRPC Authors
import static com.google.common.base.Preconditions.checkNotNull;
      // if run in direct executor, can cause ConcurrentModificationException.
    } else {
    checkNotNull(executor, "executor");
 * You may obtain a copy of the License at
}
    }
      for (Listener listener : savedListeners) {
 * Licensed under the Apache License, Version 2.0 (the "License");

 */
import java.util.ArrayList;

import io.grpc.ConnectivityState;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
      }
   * <p>The {@code executor} must be one that can run RPC call listeners.
