  }
      Iterator<T> serviceLoader,
 * Copyright 2017 The gRPC Authors
import java.util.Iterator;
        klass,
  public static boolean isAndroid(ClassLoader cl) {


  }
  @VisibleForTesting
  private InternalServiceProviders() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at

      PriorityAccessor<T> priorityAccessor) {
public final class InternalServiceProviders {
  public static <T> Iterable<T> getCandidatesViaServiceLoader(Class<T> klass, ClassLoader cl) {
  }
  /**
    return loadAll(
    T get();
 *
  @Deprecated
   */
   * Accessor for method.

import java.util.ServiceLoader;
      Iterable<Class<?>> hardCodedClasses,
   */
    return ServiceProviders.loadAll(klass, serviceLoader, hardCodedClasses::get, priorityAccessor);
 *
import java.util.List;
  public interface PriorityAccessor<T> extends ServiceProviders.PriorityAccessor<T> {}
import com.google.common.annotations.VisibleForTesting;
    return ServiceProviders.isAndroid(cl);
  @VisibleForTesting
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
   * Accessor for method.
      PriorityAccessor<T> priorityAccessor) {
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
    return ServiceProviders.getCandidatesViaHardCoded(klass, hardcoded);
}
package io.grpc;
        priorityAccessor);
  }
        ServiceLoader.load(klass, classLoader).iterator(),
   * Accessor for {@link ServiceProviders#isAndroid}.
  }
  /**
   */
      Class<T> klass,
  public static <T> Iterable<T> getCandidatesViaHardCoded(

   */
 * limitations under the License.

      Class<T> klass,
        () -> hardCodedClasses,
  /**
 * you may not use this file except in compliance with the License.

   */
      ClassLoader classLoader,
  public static <T> List<T> loadAll(
      Supplier<Iterable<Class<?>>> hardCodedClasses,
   * Accessor for method.


  /**
  /**
  }
    return ServiceProviders.getCandidatesViaServiceLoader(klass, cl);
 *
   * Accessor for method.
@Internal

  public static <T> List<T> loadAll(
 */
      Class<T> klass, Iterable<Class<?>> hardcoded) {
  public interface Supplier<T> {
 *     http://www.apache.org/licenses/LICENSE-2.0
/*
