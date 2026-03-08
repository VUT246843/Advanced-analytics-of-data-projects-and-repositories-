 * Copyright 2020 The gRPC Authors
 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
  }

    checkState(refs > 0, "reference reached 0");
// TODO(chengyuanzhang): move this class into LoadStatsManager2.

    this.instance = instance;
  private int refs;
 * See the License for the specific language governing permissions and
  }
 * limitations under the License.
  }
}
 *
  private final T instance;
 *
    refs++;
 * A reference count wrapper for objects. This class does not take the ownership for the object,
  }
 */
final class ReferenceCounted<T> {
import static com.google.common.base.Preconditions.checkNotNull;
  void retain() {
    refs--;
    checkNotNull(instance, "instance");
 */

/**
    return instance;


 * you may not use this file except in compliance with the License.
    return new ReferenceCounted<>(instance);
/*
  void release() {

  }

  static <T> ReferenceCounted<T> wrap(T instance) {
 * counts being leaked.

  int getReferenceCount() {
 * distributed under the License is distributed on an "AS IS" BASIS,
  T get() {
 * <p>Intended for a container class to keep track of lifecycle for elements it contains. This
 * but only provides usage counting. The real owner of the wrapped object is responsible for
 * Unless required by applicable law or agreed to in writing, software
 * You may obtain a copy of the License at
 *
    return refs;
 *
package io.grpc.xds.client;
import static com.google.common.base.Preconditions.checkState;
 * Licensed under the Apache License, Version 2.0 (the "License");
  private ReferenceCounted(T instance) {

 * managing the lifecycle of the object.
 * wrapper itself should never be returned to the consumers of the elements to avoid reference
