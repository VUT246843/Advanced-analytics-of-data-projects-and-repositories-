
}
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return new SharedResourcePool<>(resource);
package io.grpc.internal;
 * See the License for the specific language governing permissions and

 *
    SharedResourceHolder.release(resource, (T) object);
  public static <T> SharedResourcePool<T> forResource(SharedResourceHolder.Resource<T> resource) {
 */
 * Unless required by applicable law or agreed to in writing, software
    return SharedResourceHolder.get(resource);
  }

 * you may not use this file except in compliance with the License.
  @Override
  private final SharedResourceHolder.Resource<T> resource;
  }
  @SuppressWarnings("unchecked")
 * You may obtain a copy of the License at
 */
  public T returnObject(Object object) {
  }
 * distributed under the License is distributed on an "AS IS" BASIS,

/*

    this.resource = resource;
  private SharedResourcePool(SharedResourceHolder.Resource<T> resource) {
 * An ObjectPool backed by a {@link SharedResourceHolder.Resource}.
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * limitations under the License.
public final class SharedResourcePool<T> implements ObjectPool<T> {
  public T getObject() {
  @Override
 * Copyright 2016 The gRPC Authors
  }
/**

 *
 *     http://www.apache.org/licenses/LICENSE-2.0
    return null;
