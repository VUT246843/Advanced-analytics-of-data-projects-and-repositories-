  // The sole holder instance.
    final Instance cached = instances.get(resource);
  private final ScheduledExecutorFactory destroyerFactory;
import com.google.common.base.Preconditions;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  synchronized <T> T getInternal(Resource<T> resource) {

    if (instance == null) {
}
 *     http://www.apache.org/licenses/LICENSE-2.0
    final Object payload;
   * Visible to unit tests.
   * Visible to unit tests.
        destroyer = destroyerFactory.createScheduledExecutor();
      instance.destroyTask.cancel(false);
import java.util.IdentityHashMap;
   */
import javax.annotation.concurrent.ThreadSafe;
   *
    /**
            }
      this.payload = payload;
 * limitations under the License.
  synchronized <T> T releaseInternal(final Resource<T> resource, final T instance) {
 *


   */
     */
    return holder.getInternal(resource);
    ScheduledExecutorService createScheduledExecutor();
  }
  public interface Resource<T> {
   * reference to the instance with the null returned by this method.
import java.util.concurrent.Executors;
        public ScheduledExecutorService createScheduledExecutor() {
   *
    this.destroyerFactory = destroyerFactory;
    T create();
    Preconditions.checkArgument(instance == cached.payload, "Releasing the wrong instance");
   * <p>The instance must have been obtained from {@link #get(Resource)}. Otherwise will throw
   * new one with the given factory.
     * Destroy the given instance.
 * See the License for the specific language governing permissions and
package io.grpc.internal;
    Instance instance = instances.get(resource);
            if (instances.isEmpty()) {
     * Create a new instance of the resource.
          return Executors.newSingleThreadScheduledExecutor(
 * Unless required by applicable law or agreed to in writing, software


/**
              return;
              GrpcUtil.getThreadFactory("grpc-shared-destroyer-%d", true));
          }
  SharedResourceHolder(ScheduledExecutorFactory destroyerFactory) {
      if (destroyer == null) {
              destroyer = null;
    }
 * <p>A resource is identified by the reference of a {@link Resource} object, which is typically a

  }
          resource.close(instance);
 *
   * @see #get(Resource)
  }
    return holder.releaseInternal(resource, instance);
    }
  private final IdentityHashMap<Resource<?>, Instance> instances =
   * Releases an instance of the given resource.
 *
   *
      });
    }
@ThreadSafe
    if (cached == null) {
  /**
/*
    // Always returning null
  /**

    }

    return (T) instance.payload;
            if (cached.refcount != 0) {
    void close(T instance);
          synchronized (SharedResourceHolder.this) {
  @SuppressWarnings("unchecked")

  /**
 * A holder for shared resource singletons.
            }

   * IllegalArgumentException.
    instance.refcount++;
  public static <T> T get(Resource<T> resource) {
 * <p>Resources are ref-counted and shut down after a delay when the ref-count reaches zero.
public final class SharedResourceHolder {
        }

 * Copyright 2014 The gRPC Authors
        @Override
 * life-cycles.
 *
   */
    /**
        }
      }
    Instance(Object payload) {
  }
   * @return a null which the caller can use to clear the reference to that instance.
   * Try to get an existing instance of the given resource. If an instance does not exist, create a

 * <p>Components like client channels and servers need certain resources, e.g. a thread pool, to
 * singleton, provided to the get() and release() methods. Each Resource object (not its class) maps

   *
   */
 *
      }), DESTROY_DELAY_SECONDS, TimeUnit.SECONDS);
    int refcount;
  }
 * run. If the user has not provided such resources, these components will use a default one, which
      instance = new Instance(resource.create());
 * You may obtain a copy of the License at
  private static class Instance {
  static final long DESTROY_DELAY_SECONDS = 1;
  // Visible to tests that would need to create instances of the holder.
   * @param resource the singleton object that identifies the requested static resource
    Preconditions.checkState(cached.refcount > 0, "Refcount has already reached zero");
 * to an object cached in the holder.
      Preconditions.checkState(cached.destroyTask == null, "Destroy task already scheduled");
      new ScheduledExecutorFactory() {
            // Refcount may have gone up since the task was scheduled. Re-check it.
 * is shared as a static resource. This class holds these default resources and manages their
  /**
        @Override
import java.util.concurrent.TimeUnit;
   *
  }
      // Schedule a delayed task to destroy the resource.
        public void run() {
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @param resource the singleton Resource object that identifies the released static resource


  }
      instance.destroyTask = null;
  public static <T> T release(final Resource<T> resource, final T instance) {
   */
 */
    return null;
              destroyer.shutdown();
      throw new IllegalArgumentException("No cached instance found for " + resource);
   * @param instance the released static resource
  private static final SharedResourceHolder holder = new SharedResourceHolder(
   * <p>Caller must not release a reference more than once. It's advisory that you clear the
    }
import java.util.concurrent.ScheduledExecutorService;
 *
  interface ScheduledExecutorFactory {
  /**
     */
 */

      new IdentityHashMap<>();
   * Defines a resource, and the way to create and destroy instances of it.
    if (cached.refcount == 0) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      cached.destroyTask = destroyer.schedule(new LogExceptionRunnable(new Runnable() {
    cached.refcount--;

  private ScheduledExecutorService destroyer;
  }
      instances.put(resource, instance);
    if (instance.destroyTask != null) {
import java.util.concurrent.ScheduledFuture;
    ScheduledFuture<?> destroyTask;
   *
            instances.remove(resource);
 * you may not use this file except in compliance with the License.
