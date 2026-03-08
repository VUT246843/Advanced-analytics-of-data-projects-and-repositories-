    }
          break;
      addMethod = null;

  private static final Object[] one = new Object[] { 1L };
      sumMethodLookup = klass.getMethod("sum");
    }

package io.grpc.internal;
      throw new RuntimeException(e);
    if (caught == null && defaultConstructorLookup != null) {
  private static final RuntimeException initializationException;
      throw new RuntimeException(e);
      addMethod.invoke(instance, delta == 1L ? one : new Object[] { delta });
 * Licensed under the Apache License, Version 2.0 (the "License");
    try {
        if (ctor.getParameterTypes().length == 0) {
  private final Object instance;
    } catch (InvocationTargetException e) {
/*
      return (Long) sumMethod.invoke(instance);
          e);
    if (initializationException != null) {

      addMethod = addMethodLookup;

      instance = defaultConstructor.newInstance();
}
    } catch (InstantiationException e) {
 *
    Method addMethodLookup = null;
      initializationException = new RuntimeException(caught);
  }
    } catch (IllegalAccessException e) {
 */
  /**
  public long value() {
  public void add(long delta) {
   */
 *
  @Override
    } else {
  ReflectionLongAdderCounter() {
    try {
      }
    } catch (IllegalAccessException e) {
  static {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 * A {@link LongCounter} that is implemented with a JDK8 {@link LongAdder}. Instantiates the object
    } catch (Throwable e) {
import java.util.logging.Logger;
 * and invokes methods reflectively to avoid a compile time dependency on LongAdder.
import java.lang.reflect.InvocationTargetException;
          "LongAdder can not be found via reflection, this is normal for JDK7 and below",
    Throwable caught = null;

      throw initializationException;

      throw new RuntimeException(e);

          defaultConstructorLookup = ctor;
    try {
    Constructor<?> defaultConstructorLookup = null;
      throw new RuntimeException(e);
  private static final Logger logger = Logger.getLogger(ReflectionLongAdderCounter.class.getName());
import java.lang.reflect.Constructor;
      throw new RuntimeException(e);
      caught = e;
  }
      sumMethod = null;
      throw new RuntimeException();
      logger.log(
    }
 * Unless required by applicable law or agreed to in writing, software
    }
 * See the License for the specific language governing permissions and
      throw new RuntimeException();
    return initializationException == null;
    Class<?> klass = null;
  }
import java.util.logging.Level;

      addMethodLookup = klass.getMethod("add", Long.TYPE);
  }
      initializationException = null;
   * Returns true if the environment supports LongAdder. In other words, we are running in >= JDK8.
  private static final Constructor<?> defaultConstructor;
    Method sumMethodLookup = null;
  }
  private static final Method addMethod;

    } catch (InvocationTargetException e) {
    } catch (IllegalAccessException e) {
    }

 * You may obtain a copy of the License at
        }
      sumMethod = sumMethodLookup;
  static boolean isAvailable() {
 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
      defaultConstructor = defaultConstructorLookup;
 * Copyright 2017 The gRPC Authors
      Constructor<?>[] constructors = klass.getConstructors();
      for (Constructor<?> ctor : constructors) {
 * you may not use this file except in compliance with the License.

      defaultConstructor = null;
      klass = Class.forName("java.util.concurrent.atomic.LongAdder");
  private static final Method sumMethod;
public final class ReflectionLongAdderCounter implements LongCounter {
import java.lang.reflect.Method;
 * distributed under the License is distributed on an "AS IS" BASIS,

 */
    } catch (InvocationTargetException e) {
          Level.FINE,
    try {

/**
    }
