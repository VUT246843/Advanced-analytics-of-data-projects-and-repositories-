  public void channelBuilderHidesMethod_forAddress() throws Exception {
    Truth.assertWithMessage("Unable to find any builder classes").that(classes).isNotEmpty();
        ClassPath.from(loader).getTopLevelClassesRecursive("io.grpc");
 * You may obtain a copy of the License at
  }
      }
    assertTrue(Modifier.isStatic(method.getModifiers()));
    assertTrue(ManagedChannelBuilder.class.isAssignableFrom(method.getReturnType()));

@RunWith(Parameterized.class)

  @Test
    ImmutableSet<ClassInfo> classInfos =
import org.junit.runners.Parameterized.Parameter;
    assertSame(builderClass, method.getDeclaringClass());
import org.junit.runners.Parameterized.Parameters;
    }
import org.junit.Assume;

    // which it inherits from ForwardingChannelBuilder2.
import com.google.common.reflect.ClassPath.ClassInfo;
  @Parameter

    assertTrue(Modifier.isStatic(method.getModifiers()));
import com.google.common.reflect.ClassPath;
    // Java 9 doesn't expose the URLClassLoader, which breaks searching through the classpath
      }
public class ChannelAndServerBuilderTest {
import java.util.ArrayList;
    List<Object[]> classes = new ArrayList<>();
    return classes;

import java.lang.reflect.Method;
import java.util.List;
 */
import java.util.Collection;
  public Class<?> builderClass;
      }

package io.grpc;
        ServerBuilder.class,
    Method method = builderClass.getMethod("forAddress", String.class, int.class);
 * Copyright 2017 The gRPC Authors
  }
   * hierarchy and need to be checked for proper overrides of the static constructors.
    ImmutableSet<Class<?>> ignoreClasses = ImmutableSet.of(
 * you may not use this file except in compliance with the License.
 *
  @Test
import org.junit.Test;
  }
 *
  }
    assertTrue(ServerBuilder.class.isAssignableFrom(method.getReturnType()));
 *     http://www.apache.org/licenses/LICENSE-2.0
      Class<?> clazz = Class.forName(className, false /*initialize*/, loader);

    assertSame(builderClass, method.getDeclaringClass());
 * Unless required by applicable law or agreed to in writing, software
    assertTrue(Modifier.isStatic(method.getModifiers()));
    Assume.assumeTrue(ManagedChannelBuilder.class.isAssignableFrom(builderClass));

    Assume.assumeTrue(ServerBuilder.class.isAssignableFrom(builderClass));
    // Exceptions from the check classes themselves, and ForwardingChannelBuilder.
   */
}

import org.junit.runners.Parameterized;

        ManagedChannelBuilder.class,

    assertTrue(ManagedChannelBuilder.class.isAssignableFrom(method.getReturnType()));
import static org.junit.Assert.assertSame;
 * <p>This test does nothing on Java 9.
        ForwardingChannelBuilder.class);
 * Tests that Channel and Server builders properly hide the static constructors.
import java.lang.reflect.Modifier;
   * Returns the list of classes that have ServerBuilder or ManagedChannelBuilder in their class
import com.google.common.truth.Truth;

 * See the License for the specific language governing permissions and
      if (ignoreClasses.contains(clazz)) {
      if (className.contains("io.grpc.netty.shaded.io.netty")) {
  @Test
    // ForwardingChannelBuilder is deprecated and was stripped off of unnecessary methods,
  public void channelBuilderHidesMethod_forTarget() throws Exception {
    ClassLoader loader = ChannelAndServerBuilderTest.class.getClassLoader();
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertSame(builderClass, method.getDeclaringClass());
    Assume.assumeTrue(ManagedChannelBuilder.class.isAssignableFrom(builderClass));
    }
        continue;
          || ManagedChannelBuilder.class.isAssignableFrom(clazz)) {
      if (ServerBuilder.class.isAssignableFrom(clazz)
  /**
 *


/**
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Parameters(name = "class={0}")
      String className = classInfo.getName();
    Method method = builderClass.getMethod("forTarget", String.class);
    if (classInfos.isEmpty()) {
      return new ArrayList<>();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        classes.add(new Object[]{clazz});
        continue;
 *
 * limitations under the License.
  public static Collection<Object[]> params() throws Exception {
 */

    Method method = builderClass.getMethod("forPort", int.class);
/*
    for (ClassInfo classInfo : classInfos) {
import org.junit.runner.RunWith;
  public void serverBuilderHidesMethod_forPort() throws Exception {
import static org.junit.Assert.assertTrue;
import com.google.common.collect.ImmutableSet;
