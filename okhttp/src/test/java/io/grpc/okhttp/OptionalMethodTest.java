  private static class PrivateImpl extends PublicParent {
    assertTrue(defaultClassMethod.isSupported(new DefaultClass()));
 */
import org.junit.Test;
    }

    @SuppressWarnings("UnusedMethod")
 * Unless required by applicable law or agreed to in writing, software
 * See the License for the specific language governing permissions and
 * Tests for OptionalMethod.
 */
  }
/**
      return arg;

    @Override
      return arg;
        String.class, "testMethod", String.class);
 * Licensed under the Apache License, Version 2.0 (the "License");
        String.class, "testMethod", String.class);
    OptionalMethod<PublicParent> privateImpl = new OptionalMethod<>(
import io.grpc.okhttp.internal.OptionalMethod;
 * you may not use this file except in compliance with the License.
 *
import static org.junit.Assert.assertTrue;

    public String testMethod(String arg) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    public abstract String testMethod(String arg);
  }

      return arg;
    assertEquals("testArg", privateImpl.invokeOptional(new PrivateImpl(), "testArg"));

  public void invokeOptional() throws InvocationTargetException {

  public void isSupported() {
  }
    }
        String.class, "testMethod", String.class);
    assertEquals("testArg", defaultClassMethod.invokeOptional(new DefaultClass(), "testArg"));
    OptionalMethod<PrivateClass> privateClass = new OptionalMethod<>(
    assertTrue(privateImpl.isSupported(new PrivateImpl()));
    assertFalse(privateClass.isSupported(new PrivateClass()));
  }

import java.lang.reflect.InvocationTargetException;
    public String testMethod(String arg) {
 *     http://www.apache.org/licenses/LICENSE-2.0
        String.class, "testMethod", String.class);
    OptionalMethod<PrivateClass> privateClass = new OptionalMethod<>(
  }
  @Test
  private static class PrivateClass {
        String.class, "testMethod", String.class);
 * distributed under the License is distributed on an "AS IS" BASIS,
@RunWith(JUnit4.class)
    OptionalMethod<DefaultClass> defaultClassMethod = new OptionalMethod<>(
public class OptionalMethodTest {
 * You may obtain a copy of the License at
        String.class, "testMethod", String.class);
import static org.junit.Assert.assertEquals;


  }
import org.junit.runner.RunWith;
    OptionalMethod<DefaultClass> defaultClassMethod = new OptionalMethod<>(
  public static class DefaultClass {
 * limitations under the License.
package io.grpc.okhttp;
    assertEquals(null, privateClass.invokeOptional(new PrivateClass(), "testArg"));
    }
 * Copyright 2017 The gRPC Authors
import org.junit.runners.JUnit4;

/*
  @Test

import static org.junit.Assert.assertFalse;
 *
  public abstract static class PublicParent {

 *

}
    OptionalMethod<PublicParent> privateImpl = new OptionalMethod<>(
    public String testMethod(String arg) {
