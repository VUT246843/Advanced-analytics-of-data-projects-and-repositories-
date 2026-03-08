/**
  /**
      }
 *
   */
package io.grpc.binder.internal;
  public T get() {

 * distributed under the License is distributed on an "AS IS" BASIS,
import static com.google.common.base.Preconditions.checkState;
   *

   */
   * @throws RuntimeException if some pending listener threw when we tried to run it

public class SimplePromise<T> {
   * Returns the promised object, under the assumption that it's already been set.
 * limitations under the License.
  private T value;
 *     http://www.apache.org/licenses/LICENSE-2.0

 * most listener interfaces in the io.grpc universe.
}
 * You may obtain a copy of the License at
    }
    if (value != null) {
   *
    checkState(this.value == null, "Already set!");
 */
import java.util.List;
/*
 * be cancelled. Most importantly, this class guarantees that {@link Listener}s run one-at-a-time
   * @throws IllegalStateException if {@link #set(T)} has not yet been called
 * Copyright 2025 The gRPC Authors
   * the promised value in the case where you somehow know externally that {@link #set(T)} has
  /**
        listener.notify(value);
  public void set(T value) {
   * Provides the promised object and runs any pending listeners.
 * Placeholder for an object that will be provided later.
    checkNotNull(value, "value");
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @throws RuntimeException if already fulfilled and 'listener' threw when we tried to run it
  /**
    }
 *
   * @throws IllegalStateException if this method has already been called
      pendingListeners = null;
    void notify(T value);
  }
   *
import java.util.ArrayList;
 * See the License for the specific language governing permissions and
        pendingListeners = new ArrayList<>();
      for (Listener<T> listener : pendingListeners) {
    } else {
  public interface Listener<T> {
   * <p>Compared to {@link #runWhenSet(Listener)}, this method may be a more efficient way to access
 * and in the same order that they were scheduled. This conveniently matches the expectations of
   * Runs the given listener when this promise is fulfilled, or immediately if already fulfilled.
     */

   * "happened-before" this call.
 *
      pendingListeners.add(listener);
import static com.google.common.base.Preconditions.checkNotNull;
  public void runWhenSet(Listener<T> listener) {
  }
 * Unless required by applicable law or agreed to in writing, software
   * An object that wants to get notified when a SimplePromise has been fulfilled.
  /**
      if (pendingListeners == null) {

      }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *

     * Indicates that the associated SimplePromise has been fulfilled with the given `value`.
    return value;
 *
    /**
   */
  }
    this.value = value;
  private List<Listener<T>> pendingListeners; // Allocated lazily in the hopes it's never needed.
  }
   *
   */
 * <p>Not safe for concurrent use by multiple threads. Thread-compatible for callers that provide
      listener.notify(value);
 * <p>Similar to {@link com.google.common.util.concurrent.SettableFuture}, except it cannot fail or
 */
 * you may not use this file except in compliance with the License.
 * synchronization externally.
    checkState(value != null, "Not yet set!");

    if (pendingListeners != null) {
