 * You may obtain a copy of the License at
     * A priority, from 0 to 10 that this provider should be used, taking the current environment
 *     http://www.apache.org/licenses/LICENSE-2.0
    for (Class<?> candidate : hardcoded) {
   * The list is sorted in descending priority order.
  public static <T> List<T> loadAll(
final class ServiceProviders {
      return null;
  @VisibleForTesting
     * Checks this provider is available for use, taking the current environment into consideration.

package io.grpc;
   *
     */
    return Collections.unmodifiableList(list);
  /**
   */
      list.add(t);
        return f1.getClass().getName().compareTo(f2.getClass().getName());
    return i;
      Class.forName("android.app.Application", /*initialize=*/ false, cl);
    if (!i.iterator().hasNext()) {
   * Load providers from a hard-coded list. This avoids using getResource(), which has performance
        continue;
 *
 * See the License for the specific language governing permissions and
}
import java.util.Iterator;
   * ServiceLoader}. Does not support spi-fly and related tricks.
        int pd = priorityAccessor.getPriority(f1) - priorityAccessor.getPriority(f2);
    Iterator<T> candidates;
  /**
     * detection. A priority of 0 does not imply that the provider wouldn't work; just that it

   */
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
      throw new ServiceConfigurationError(
  @VisibleForTesting
  /**
      // AppReduce: service_loader_pass.cc

    } else if (isAndroid(klass.getClassLoader())) {
    return list;
      return true;

      candidates = serviceLoader;
   * <p>{@code serviceLoader} should be created with {@code ServiceLoader.load(MyClass.class,
    // get a reliable result.
/*
    // do not instantiate
      candidates = ServiceLoader.load(klass).iterator();
  }
import java.util.Collections;
    } else {
    }
      return null;
   * Returns true if the {@link ClassLoader} is for android.
      // Avoid getResource() on Android, which must read from a zip which uses a lot of memory
import java.util.ListIterator;
    /**

      // Tools like Proguard that perform obfuscation rewrite strings only when the class they
      Class<T> klass,
      if (!priorityAccessor.isAvailable(current)) {
    int getPriority(T provider);
 *
      candidates = getCandidatesViaHardCoded(klass, hardcoded.get()).iterator();
    List<T> list = new ArrayList<>();
      // ArrayList, AppReduce uses singletonList). We prefer to use such iterators on Android as
   * If this is not Android, returns all available implementations discovered via
      //
      // runtime if the class ends up appearing on the classpath but that class is part of a
 */
   * problems on Android (see https://github.com/grpc/grpc-java/issues/2037).
    List<T> list = new ArrayList<>();
  }
      // A rewriting tool has replaced the ServiceLoader with a List of some sort (R8 uses
      // hard-coded Class.forNames() won't be rewritten. This can cause ClassCastException at
 * you may not use this file except in compliance with the License.
      @Override
  private static <T> T createForHardCoded(Class<T> klass, Class<?> rawClass) {
    }
     * If {@code false}, no other methods are safe to be called.
      // all and so would be skipped. We want to skip in this case as well.
import java.util.List;
      // Specify a class loader instead of null because we may be running under Robolectric
   * An interface that allows us to get priority information about a provider.
      // This allows frameworks like http://aries.apache.org/modules/spi-fly.html to plug in.
import java.util.ServiceConfigurationError;
      if (t == null) {
   * For testing only: Loads service providers for the {@code klass} service using {@link

import java.util.ServiceLoader;

  public static <T> Iterable<T> getCandidatesViaServiceLoader(Class<T> klass, ClassLoader cl) {
      return rawClass.asSubclass(klass).getConstructor().newInstance();
      Supplier<Iterable<Class<?>>> hardcoded,
 * Copyright 2017 The gRPC Authors
  }

     * into consideration. 5 should be considered the default, and then tweaked based on environment
    /**
    }
    }
  public interface PriorityAccessor<T> {
 *
    if (serviceLoader instanceof ListIterator) {
      Iterator<T> serviceLoader,
    Iterable<T> i = ServiceLoader.load(klass, cl);
  static <T> Iterable<T> getCandidatesViaHardCoded(Class<T> klass, Iterable<Class<?>> hardcoded) {
      public int compare(T f1, T f2) {

  }
      T current = candidates.next();
   * MyClass.class.getClassLoader()).iterator()} in order to be detected by R8 so that R8 full mode
      list.add(current);
      final PriorityAccessor<T> priorityAccessor) {
  /**
      candidates = serviceLoader;
    boolean isAvailable(T provider);
     */
   * will keep the constructors for the provider classes.
    }
    try {
          String.format("Provider %s could not be instantiated %s", rawClass.getName(), t), t);
  /**
      }
import com.google.common.base.Supplier;
      }
          return pd;
import com.google.common.annotations.VisibleForTesting;
      // separate copy of grpc. With tools like Maven Shade Plugin the class wouldn't be found at
        if (pd != 0) {
import java.util.Comparator;
      // R8: https://r8.googlesource.com/r8/+/490bc53d9310d4cc2a5084c05df4aadaec8c885d/src/main/java/com/android/tools/r8/ir/optimize/ServiceLoaderRewriter.java
      T t = createForHardCoded(klass, candidate);
  }
  private ServiceProviders() {
      // instances will have already been created, so it seems we should use them.
    } catch (Throwable t) {
import java.util.ArrayList;
      }
        continue;
    } catch (Exception e) {
    }));
    }
 * Unless required by applicable law or agreed to in writing, software
   */
     * should be last in line.
   */
  }
    // Sort descending based on priority.  If priorities are equal, compare the class names to
   * If this is Android, returns all available implementations in {@code hardcoded}.
    } catch (ClassCastException ex) {
    try {
   * {@link ServiceLoader}.
    Collections.sort(list, Collections.reverseOrder(new Comparator<T>() {
      // If Application isn't loaded, it might as well not be Android.
      // reference is known, as otherwise they wouldn't know its new name. This means some
  }
    while (candidates.hasNext()) {

        }
      // Attempt to load using the context class loader and ServiceLoader.

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      return false;
    } else if (!serviceLoader.hasNext()) {
      // they won't need reflection like the hard-coded list does. In addition, the provider
  static boolean isAndroid(ClassLoader cl) {
   */
 * Licensed under the Apache License, Version 2.0 (the "License");
