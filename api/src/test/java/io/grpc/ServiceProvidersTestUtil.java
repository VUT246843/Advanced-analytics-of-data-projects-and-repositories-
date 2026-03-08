   *
   */
    Object instance = ctor.newInstance();
import java.util.HashSet;
          return super.loadClass(name, resolve);

   * <p>{@code callableClassName} is a {@code Callable<Iterable<Class<?>>} rather than the iterable
}
    Class<?> klass = Class.forName(callableClassName, true, cl);
 */
    Constructor<?> ctor = klass.getDeclaredConstructor();
 * Unless required by applicable law or agreed to in writing, software
          invokeIteratorCallable(callableClassName, cl), Object.class);
 *     http://www.apache.org/licenses/LICENSE-2.0
  static void testHardcodedClasses(
          .that(results).isEmpty();
 * Copyright 2018 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
    } finally {
      Object[] results = Iterators.toArray(
 * Licensed under the Apache License, Version 2.0 (the "License");
        } else {
  private static Iterator<?> invokeIteratorCallable(
   *
/*
    };
        }
          .that(notLoaded).isEmpty();
    return (Iterator<?>) callMethod.invoke(instance);
      Thread.currentThread().setContextClassLoader(ccl);
  }

        if (notLoaded.remove(name)) {
import java.util.Iterator;
      @Override
  /**

 * You may obtain a copy of the License at
      String callableClassName, ClassLoader cl) throws Exception {
 *
 * you may not use this file except in compliance with the License.

      String callableClassName,
      public Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {
      Thread.currentThread().setContextClassLoader(cl);
   * testing class path.
   * classes were loaded.
    try {
import java.util.regex.Pattern;
   * class name itself so that the iterable class can be non-public.
      assertWithMessage("The Iterable loaded a class that was not in hardcodedClassNames")
import com.google.common.collect.Iterators;
          "The Iterable did not attempt to load some classes from hardcodedClassNames")
 *
      assertWithMessage(
    final Set<String> notLoaded = new HashSet<>(hardcodedClassNames);
    cl = new ClassLoader(cl) {
package io.grpc;

   * Creates an iterator from the callable class via reflection, and checks that all expected
      Set<String> hardcodedClassNames) throws Exception {
    // Ensure that the context class loader is not an accidental backdoor.
    ClassLoader ccl = Thread.currentThread().getContextClassLoader();
import java.util.Set;
  }
    }
      }
    Method callMethod = klass.getMethod("call");
   * <p>We accept class names as input so that we can test against classes not in the
import static com.google.common.truth.Truth.assertWithMessage;
 * limitations under the License.
import java.lang.reflect.Method;
 *
 * See the License for the specific language governing permissions and
    cl = new StaticTestingClassLoader(cl, Pattern.compile("io\\.grpc\\.[^.]*"));
          throw new ClassNotFoundException();
final class ServiceProvidersTestUtil {
      ClassLoader cl,
    // Some classes fall back to the context class loader.
import java.lang.reflect.Constructor;
