
   */
  /**
   * @return the previous value associated with key, otherwise {@code null}
 *
 * See the License for the specific language governing permissions and
  boolean hasCacheEntry(K key);
  V cache(K key, V value);
    /** Removed due to error. */
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
/** An LruCache is a cache with least recently used eviction. */

  /** Closes underlying resources. */
    EXPLICIT,

   * EvictionListener} with {@link EvictionType#EXPLICIT}.
    EXPIRED,
    /**
   * Returns cached value for given key if exists, otherwise {@code null}. This operation doesn't
  /** A Listener notifies cache eviction events. */
   * Invalidates an entry for given key if exists. This operation will trigger {@link
  @Nullable
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Nullable
  @Nullable
    SIZE,
  /**
 *     http://www.apache.org/licenses/LICENSE-2.0
   * return already expired cache entry.
  @CheckReturnValue
   *
    /** Evicted by replacement. */
   */
  /**
   * @return the previous value associated with key, otherwise {@code null}
  /**
   * true size, because there might be already expired cache.
  interface EvictionListener<K, V> {
    REPLACED
  @CheckReturnValue
  @CheckReturnValue
}
     * Notifies the listener when any cache entry is evicted. Implementation can assume that this
    ERROR,
   */


    /** Evicted due to entry expired. */
 * limitations under the License.
    /** Evicted due to size limit. */
  /** Type of cache eviction. */
 * you may not use this file except in compliance with the License.

   */
 * You may obtain a copy of the License at
    void onEviction(K key, V value, EvictionType cause);
  void invalidateAll();

  V read(K key);
 */
   */
   * replaced to the new value.
     * consider offloading the task to {@link java.util.concurrent.Executor}.
/*


  int estimatedSize();
   * Invalidates cache entries for all keys. This operation will trigger {@link EvictionListener}

 *

   * with {@link EvictionType#EXPLICIT}.
     */

     * method is called serially. Implementation should be non blocking, for long running task
    /** Explicitly removed by user. */
  V invalidate(K key);
  }
   * Populates a cache entry. If the cache entry for given key already exists, the value will be
import com.google.errorprone.annotations.CheckReturnValue;
package io.grpc.rls;
   * Returns the estimated number of entry of the cache. Note that the size can be larger than its
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Unless required by applicable law or agreed to in writing, software
  enum EvictionType {

  void close();
interface LruCache<K, V> {
  }
  /**
 * Copyright 2020 The gRPC Authors
import javax.annotation.Nullable;
  /** Returns {@code true} if given key is cached. */
   *
