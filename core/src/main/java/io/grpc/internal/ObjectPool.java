 * distributed under the License is distributed on an "AS IS" BASIS,
package io.grpc.internal;


/*
   * Return the object to the pool.  The caller should not use the object beyond this point.

 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
/**
   */
   * Get an object from the pool.
public interface ObjectPool<T> {
 * Copyright 2016 The gRPC Authors
   *
 */
import javax.annotation.concurrent.ThreadSafe;
   * @return always {@code null}
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
  T returnObject(Object object);
 *
@ThreadSafe
  /**
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */
  /**

 * An object pool.
 * Unless required by applicable law or agreed to in writing, software
 */
}
  T getObject();
