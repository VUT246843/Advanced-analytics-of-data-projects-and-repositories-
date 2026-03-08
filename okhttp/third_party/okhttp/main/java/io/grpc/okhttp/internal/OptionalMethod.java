      // None.
   * @param methodParams the method parameter types
      method = clazz.getMethod(methodName, parameterTypes);
    return getMethod(target.getClass()) != null;
    }
    } catch (InvocationTargetException e) {
   */
 */
   * supported. See also {@link #invokeWithoutCheckedException(Object, Object...)}.
        method = null;
   * Perform a lookup for the method. No caching.
   * must also be compatible. The method must also be public.
    try {
   */
/*
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Invokes the method on {@code target} with {@code args}. Throws an error if the method is not

      if (targetException instanceof RuntimeException) {
   * @throws IllegalArgumentException if the arguments are invalid
    Method m = getMethod(target.getClass());
 *  Unless required by applicable law or agreed to in writing, software
 * Duck-typing for methods: Represents a method that may or may not be present on an object.
 */
    try {

      error.initCause(e);
  private final Class<?> returnType;
 * @param <T> the type of the object the method might be on, typically an interface or base class
package io.grpc.okhttp.internal;
      method = getPublicMethod(clazz, methodName, methodParams);
   */
   */
      return m.invoke(target, args);
  /** The return type of the method. null means "don't care". */
      }
   * @throws InvocationTargetException if the invocation throws an exception
   * Returns true if the method exists on the supplied {@code target}.
  @SuppressWarnings("rawtypes")
  public Object invokeOptionalWithoutCheckedException(T target, Object... args) {
    } catch (NoSuchMethodException e) {
 *
      AssertionError error = new AssertionError("Unexpectedly could not call: " + m);
      }

import java.lang.reflect.InvocationTargetException;
  }
    }
 *  limitations under the License.

   *
  }
  private final String methodName;
      if (method != null
        return getPublicMethod(clazz.getSuperclass(), methodName, parameterTypes);
        // If the return type is non-null it must be compatible.
    if (m == null) {
    if (m == null) {
    Method m = getMethod(target.getClass());

    try {
    } catch (IllegalAccessException e) {
      }
      if (clazz == null) {
 *  distributed under the License is distributed on an "AS IS" BASIS,
  public Object invoke(T target, Object... args) throws InvocationTargetException {
 *  contributor license agreements.  See the NOTICE file distributed with
   * @param returnType the return type to required, null if it does not matter
public class OptionalMethod<T> {
        throw (RuntimeException) targetException;
    }
    Method method = null;
      return null;
   * public then {@code null} is returned. See also
   * Invokes the method on {@code target}.  If the method does not exist or is not
   * @throws IllegalArgumentException if the arguments are invalid
  public boolean isSupported(T target) {
      }
    return method;
  /**
 *  The ASF licenses this file to You under the Apache License, Version 2.0
 *  (the "License"); you may not use this file except in compliance with
   */
   * @throws IllegalArgumentException if the arguments are invalid


   * Invokes the method on {@code target}. Throws an error if the method is not supported. Any
   * checked exceptions are wrapped in an {@link AssertionError}.
   * {@link #invokeOptionalWithoutCheckedException(Object, Object...)}.
      return invoke(target, args);
   * Creates an optional method.
      throw error;
  @SuppressWarnings("rawtypes")
   *
  public OptionalMethod(Class<?> returnType, String methodName, Class... methodParams) {
  }
        return null;
   *
    } catch (InvocationTargetException e) {
    if (methodName != null) {
import java.lang.reflect.Method;
   * public then {@code null} is returned. Any RuntimeException thrown by the method is thrown,
      throw error;
  /**
  private static Method getPublicMethod(Class<?> clazz, String methodName, Class[] parameterTypes) {
/*
      Throwable targetException = e.getTargetException();
   * RuntimeException thrown by the method is thrown, checked exceptions are wrapped in
 *  Licensed to the Apache Software Foundation (ASF) under one or more
        method = null;
    }
      Throwable targetException = e.getTargetException();

    }
  /**
    try {
   * @throws IllegalArgumentException if the arguments are invalid
   *
    try {
    return method;
      error.initCause(targetException);

   * an {@link AssertionError}.
      AssertionError error = new AssertionError("Unexpected exception");
      return invokeOptional(target, args);
    } catch (IllegalAccessException e) {

  }
      return m.invoke(target, args);
  /**
      return null;
  }
import java.lang.reflect.Modifier;
      AssertionError error = new AssertionError("Unexpected exception");
        throw (RuntimeException) targetException;
      throw new AssertionError("Method " + methodName + " not supported for object " + target);
   */
  }
      if ((method.getModifiers() & Modifier.PUBLIC) == 0) {
 */

   * @param methodName the name of the method
   *
    this.returnType = returnType;
 * Forked from OkHttp 2.5.0
      throw error;
/**
    Method method = null;
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
    }

  /**
    }
  /**
   * Invokes the method on {@code target} with {@code args}. If the method does not exist or is not
   */
      }
   * @throws InvocationTargetException if the invocation throws an exception
      error.initCause(targetException);
  public Object invokeOptional(T target, Object... args) throws InvocationTargetException {
 *  the License.  You may obtain a copy of the License at
    this.methodName = methodName;
   * the {@link OptionalMethod} was created. If the return type is specified (i.e. non-null) it
  public Object invokeWithoutCheckedException(T target, Object... args) {
      // Method should be public: we checked.
 *  this work for additional information regarding copyright ownership.
    this.methodParams = methodParams;

   * In order to return a method the method name and arguments must match those specified when

 *  See the License for the specific language governing permissions and
  /**

  private Method getMethod(Class<?> clazz) {
      }
          && returnType != null
 *

      if ((clazz.getModifiers() & Modifier.PUBLIC) == 0) {
  }
          && !returnType.isAssignableFrom(method.getReturnType())) {
      if (targetException instanceof RuntimeException) {
}
  private final Class[] methodParams;
  @SuppressWarnings("rawtypes")
 *
