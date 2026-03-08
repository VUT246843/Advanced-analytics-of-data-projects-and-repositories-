      try {
 *
 * closed by calling {@link Closeable#close()} when ref-count reaches zero.
import static com.google.common.base.Preconditions.checkNotNull;
  private static final class Instance<V extends Closeable> {
    Instance<V> instance = instances.get(key);
    this.valueFactory = valueFactory;
      refCount++;
    }
 * @param <V> Value type for the map - it should be a {@link Closeable}
  }
 */

/**
    V create(K key);

 * You may obtain a copy of the License at
      return instance.acquire();
    }
 *
        instances.remove(key);
   * @return a null which the caller can use to clear the reference to that instance.
 *
   *
   * <p>The instance must have been obtained from {@link #get(Object)}. Otherwise will throw
   */
  }
import java.util.Map;
 *     http://www.apache.org/licenses/LICENSE-2.0
      checkState(refCount > 0, "refCount has to be > 0");
   * Releases an instance of the given value.
 * @param <K> Key type for the map
 *
    if (instance == null) {
    checkArgument(cached != null, "No cached instance found for %s", key);
    Instance<V> cached = instances.get(key);
import javax.annotation.concurrent.ThreadSafe;
      instances.put(key, instance);
    if (cached.release()) {
  public V release(K key, V value) {
import com.google.errorprone.annotations.CheckReturnValue;
    /** Decrement refCount and return true if it has reached 0. */
 * factory {@link ValueFactory} to create a new instance of V as needed. Values are ref-counted and
    Instance(V value) {
      return instance.value;
   *
  }
    checkArgument(value == cached.value, "Releasing the wrong instance");
    checkNotNull(key, "key");
    }
  private final ValueFactory<K, V> valueFactory;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * <p>A key (of generic type K) identifies a provider (of generic type V). The map also depends on a
      this.value = value;
   * @param value the instance to be released
  }
      return value;
    V acquire() {
    final V value;
   * using the provided {@link ValueFactory &lt;K, V&gt;}
    checkNotNull(key, "key");

    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 * you may not use this file except in compliance with the License.
  }


    return null;
  public V get(K key) {
      }
  }
public final class ReferenceCountingMap<K, V extends Closeable> {
@ThreadSafe

}
    } else {
  @CheckReturnValue
   * Gets an existing instance of a provider. If it doesn't exist, creates a new one
 * limitations under the License.
  }
  private synchronized V getInternal(K key) {
    }
  private synchronized V releaseInternal(K key, V value) {
  /**
 * Copyright 2019 The gRPC Authors
    private int refCount;
  /**
      } finally {

   *
    checkNotNull(valueFactory, "valueFactory");
      return --refCount == 0;
    boolean release() {
  public interface ValueFactory<K, V extends Closeable> {
 * A map for managing reference-counted shared resources - typically providers.

        cached.value.close();
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @param key for the instance to be released
    return getInternal(key);
import static com.google.common.base.Preconditions.checkArgument;

   * <p>Caller must not release a reference more than once. It's advised that you clear the
  private final Map<K, Instance<V>> instances = new HashMap<>();
 * Unless required by applicable law or agreed to in writing, software
    // Always return null
import java.util.HashMap;
   */

 *
package io.grpc.xds.internal.security;
  /** A factory to create a value from the given key. */
  public ReferenceCountingMap(ValueFactory<K, V> valueFactory) {

/*
      instance = new Instance<>(valueFactory.create(key));
    return releaseInternal(key, value);
   * IllegalArgumentException.
import static com.google.common.base.Preconditions.checkState;
 */
   * reference to the instance with the null returned by this method.
    /** Increment refCount and acquire a reference to value. */
      this.refCount = 1;
 * See the License for the specific language governing permissions and
    checkNotNull(value, "value");



