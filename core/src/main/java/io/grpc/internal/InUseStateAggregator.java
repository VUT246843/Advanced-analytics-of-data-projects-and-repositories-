      boolean removed = inUseObjects.remove(object);
      inUseObjects.add(object);
   * Called when the aggregated in-use state has changed to false, which means no object is in use.
  public final void updateObjectInUse(T object, boolean inUse) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  /**
 *
 */
      if (inUseObjects.contains(object)) {
package io.grpc.internal;
   * in use.
  /**
   * Called when the aggregated in-use state has changed to true, which means at least one object is
 * See the License for the specific language governing permissions and
        handleInUse();
/*
   * @return {@code true} if any of the given objects are in use.
  public final boolean isInUse() {
    int origSize = inUseObjects.size();
    }
  /**
    return false;

  protected abstract void handleNotInUse();
   */
 * Copyright 2016 The gRPC Authors
        return true;
import java.util.IdentityHashMap;
      }
    } else {
    }
   */
   * Returns {@code true} if any of the given objects are in use.
  }


  }


 *     http://www.apache.org/licenses/LICENSE-2.0
 * Aggregates the in-use state of a set of objects.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * distributed under the License is distributed on an "AS IS" BASIS,
 * you may not use this file except in compliance with the License.
      if (removed && origSize == 1) {
import java.util.Set;
  }
  protected abstract void handleInUse();
  /**
   * @param objects The objects to consider.
 * limitations under the License.
   * <p>This may call into {@link #handleInUse} or {@link #handleNotInUse} when appropriate.
      }
  private final Set<T> inUseObjects = Collections.newSetFromMap(new IdentityHashMap<T,Boolean>());
   *
}
/**

    for (Object object : objects) {
        handleNotInUse();
 * You may obtain a copy of the License at
@NotThreadSafe

  public final boolean anyObjectInUse(Object... objects) {
   *
 */
    return !inUseObjects.isEmpty();
import java.util.Collections;
import javax.annotation.concurrent.NotThreadSafe;
   * Update the in-use state of an object. Initially no object is in use.

 *
    if (inUse) {
      }
public abstract class InUseStateAggregator<T> {
 * Unless required by applicable law or agreed to in writing, software

 *
   */
   */
      if (origSize == 0) {
