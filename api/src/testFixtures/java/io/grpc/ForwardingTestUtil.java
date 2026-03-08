 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.Collection;
     */
   * methods to the delegate, except for those in skippedMethods.  This does NOT verify that return
      T mockDelegate,
        new ArgumentProvider() {
        skipToString = true;
      }
import com.google.common.base.MoreObjects;
        continue;
          || Modifier.isFinal(method.getModifiers())
   * @param delegateClass The class whose methods should be forwarded.
   * Provides arguments for forwarded methods tested in {@link #testMethodsForwarded}.
 *
        delegateClass, mockDelegate, forwarder, skippedMethods,
      ArgumentProvider argProvider) throws Exception {
      T forwarder,
   * @param forwarder The forwarder object that forwards to the mockDelegate.

          }
 */
      String expected =
import static org.junit.Assert.assertTrue;
/*

    testMethodsForwarded(

   * @param forwarder The forwarder object that forwards to the mockDelegate.
          || Modifier.isPrivate(method.getModifiers())
    }
      }
import javax.annotation.Nullable;
 * See the License for the specific language governing permissions and
    assertFalse(mockingDetails(forwarder).isMock());
 *
import java.lang.reflect.Method;
          MoreObjects.toStringHelper(forwarder).add("delegate", mockDelegate).toString();
  }
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
 * Copyright 2017 The gRPC Authors
   * @param mockDelegate The mockito mock of the delegate class.
      Class<T> delegateClass,
  public static <T> void testMethodsForwarded(
  public static <T> void testMethodsForwarded(
  /**
   * methods to the delegate, except for those in skippedMethods.  This does NOT verify that
import static org.mockito.Mockito.verify;
      Class<T> delegateClass,
import com.google.common.base.Defaults;
     * Return an instance of the given class to be used as an argument passed to one method call.
    }
   * @param argProvider provides argument to be passed to tested forwarding methods.
          || skippedMethods.contains(method)) {
      for (int i = 0; i < argTypes.length; i++) {
        method.invoke(verify(mockDelegate), args);
 */
public final class ForwardingTestUtil {
          public Object get(Method method, int argPos, Class<?> clazz) {
      Class<?>[] argTypes = method.getParameterTypes();
  }
      String actual = forwarder.toString();
import static org.junit.Assert.assertEquals;
  /**
      method.invoke(forwarder, args);
import java.lang.reflect.Modifier;
      T mockDelegate,
   */
        }
 *     http://www.apache.org/licenses/LICENSE-2.0
    boolean skipToString = false;
    if (!skipToString) {
 *
   * values are forwarded properly, and can only verify the propagation of arguments for which
  /**
        ae.initCause(e);
        throw ae;
    @Nullable Object get(Method method, int argPos, Class<?> clazz);
      if (Modifier.isStatic(method.getModifiers())
package io.grpc;
  }
      if (method.getName().equals("toString")) {
        if ((args[i] = argProvider.get(method, i, argTypes[i])) == null) {
      } catch (InvocationTargetException e) {
   * @param skippedMethods A collection of methods that are skipped by the test.
   * {@code argProvider} returns distinctive non-null values.
      Collection<Method> skippedMethods) throws Exception {

   */
     *
    for (Method method : skippedMethods) {
      }
    /**
   * @param skippedMethods A collection of methods that are skipped by the test.
    assertTrue(mockingDetails(mockDelegate).isMock());
/**
        AssertionError ae =
      T forwarder,
   */
   *
}
   * Use reflection to perform a basic sanity test. The forwarding class should forward all public
  public interface ArgumentProvider {
    }
          args[i] = Defaults.defaultValue(argTypes[i]);
   * arguments or return values are forwarded properly.
      try {
 * Unless required by applicable law or agreed to in writing, software
    for (Method method : delegateClass.getDeclaredMethods()) {
import java.lang.reflect.InvocationTargetException;
            new AssertionError(String.format("Method was not forwarded: %s", method));
      assertEquals("Method toString() was not forwarded properly", expected, actual);
        });
 * Licensed under the Apache License, Version 2.0 (the "License");
   *
      Collection<Method> skippedMethods,
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
   * @param delegateClass The class whose methods should be forwarded.

import static org.mockito.Mockito.mockingDetails;
     * @return a value to be passed as an argument.  If {@code null}, {@link Defaults#defaultValue}
import static junit.framework.TestCase.assertFalse;
     * method once.  It is recommended that each invocation returns a distinctive object for the
   * Use reflection to perform a basic sanity test. The forwarding class should forward all public
   * @param mockDelegate The mockito mock of the delegate class.
 * A util class to help test forwarding classes.

      Object[] args = new Object[argTypes.length];
        break;

      }

            return null;
     *         will be used.
     * same type, in order to verify that arguments are passed by the tested class correctly.
     * If one method has multiple arguments with the same type, each occurrence will call this
          @Override
