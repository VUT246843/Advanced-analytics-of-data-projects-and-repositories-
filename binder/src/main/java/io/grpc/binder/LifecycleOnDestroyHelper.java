   */

   * {@code lifecycle} is destroyed, or immediately if {@code lifecycle} is already destroyed.
          new LifecycleEventObserver() {
                channel.shutdownNow();
              if (event == Lifecycle.Event.ON_DESTROY) {
      channel.shutdownNow();
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
 * Helps work around certain quirks of {@link Lifecycle#addObserver} and {@link State#DESTROYED}.
 * distributed under the License is distributed on an "AS IS" BASIS,
   * <p>Must only be called on the application's main thread.
    } else {
import androidx.annotation.MainThread;
  }
  /**
 *
 *
import androidx.lifecycle.Lifecycle.State;
 * See the License for the specific language governing permissions and
      lifecycle.addObserver(
import io.grpc.Server;
   *
 * limitations under the License.

  public static void shutdownUponDestruction(Lifecycle lifecycle, Server server) {
            }
   * lifecycle} is destroyed, or immediately if {@code lifecycle} is already destroyed.
   */
 * <p>In particular, calls to {@link Lifecycle#addObserver(LifecycleObserver)} are silently ignored
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
import androidx.lifecycle.Lifecycle;
/*
      server.shutdownNow();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          });
    if (lifecycle.getCurrentState() == State.DESTROYED) {
  public static void shutdownUponDestruction(Lifecycle lifecycle, ManagedChannel channel) {
 * Licensed under the Apache License, Version 2.0 (the "License");
public final class LifecycleOnDestroyHelper {

          new LifecycleEventObserver() {
 */
  /**
              }
            @Override
 */
                source.getLifecycle().removeObserver(this);
  private LifecycleOnDestroyHelper() {}
 * Unless required by applicable law or agreed to in writing, software
          });
import androidx.lifecycle.LifecycleEventObserver;
  }
    }
            }
import androidx.lifecycle.LifecycleOwner;
import io.grpc.ManagedChannel;
    if (lifecycle.getCurrentState() == State.DESTROYED) {
      lifecycle.addObserver(
  @MainThread
   * <p>Must only be called on the application's main thread.
   * Arranges for {@link ManagedChannel#shutdownNow()} to be called on {@code channel} just before
            @Override
 * you may not use this file except in compliance with the License.
              }
  @MainThread

/**
                server.shutdownNow();
 * Copyright 2021 The gRPC Authors
    }
}
 * You may obtain a copy of the License at
              if (event == Lifecycle.Event.ON_DESTROY) {
                source.getLifecycle().removeObserver(this);

import androidx.lifecycle.LifecycleObserver;
    } else {
 * if the owner is already destroyed.

   *
   * Arranges for {@link Server#shutdownNow()} to be called on {@code server} just before {@code
 *
package io.grpc.binder;
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
