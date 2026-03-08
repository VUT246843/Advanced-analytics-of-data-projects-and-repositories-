package io.grpc;
    assertTrue(toString.contains("name=package.service"));
          .setFullMethodName(MethodDescriptor.generateFullMethodName("package.service",
  public void failsOnNullMethod() {

          .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
    error.contains("service names");

import java.util.Arrays;
    assertThat(e).hasMessageThat().isEqualTo("methods");
  }
 * limitations under the License.

    String toString = descriptor.toString();
import com.google.common.truth.StringSubject;
          .build()));
          .setFullMethodName(MethodDescriptor.generateFullMethodName("name", "method"))
import java.util.List;
          .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
    assertTrue(toString.contains("package.service/methodOne"));
            "methodOne"))
        Arrays.<MethodDescriptor<?, ?>>asList(
  }
 * Unless required by applicable law or agreed to in writing, software
 * Copyright 2017 The gRPC Authors
    assertThat(e).hasMessageThat().isEqualTo("name");
    NullPointerException e = assertThrows(NullPointerException.class,
import static org.junit.Assert.assertTrue;
@RunWith(JUnit4.class)
          .setType(MethodType.UNARY)
  public void failsOnNonMatchingNames() {
 *
  public void failsOnNullMethods() {
  @Test
          .setFullMethodName(MethodDescriptor.generateFullMethodName("name", "method"))
    List<MethodDescriptor<?, ?>> methods = Collections.emptyList();
}
        MethodDescriptor.<Void, Void>newBuilder()
        () -> new ServiceDescriptor("name", (Collection<MethodDescriptor<?, ?>>) null));
 * distributed under the License is distributed on an "AS IS" BASIS,
          .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
import static com.google.common.truth.Truth.assertThat;
    assertThat(e).hasMessageThat().isEqualTo("duplicate name name/method");
        () -> new ServiceDescriptor("name", methods));

 *
          .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
 * you may not use this file except in compliance with the License.
  @Test
    List<MethodDescriptor<?, ?>> descriptors = Collections.<MethodDescriptor<?, ?>>singletonList(
  public void toStringTest() {
        MethodDescriptor.<Void, Void>newBuilder()
 *
  }
          .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
          .setFullMethodName(MethodDescriptor.generateFullMethodName("package.service",
 * You may obtain a copy of the License at
 */

          .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())


import io.grpc.testing.TestMethodDescriptors;
import java.util.Collection;
  @Test
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,

 */
  public void failsOnNullName() {
    assertThat(e).hasMessageThat().isEqualTo("method");
  @Test
    StringSubject error = assertThat(e).hasMessageThat();

    assertTrue(toString.contains("ServiceDescriptor"));
import org.junit.Test;
          .setFullMethodName(MethodDescriptor.generateFullMethodName("wrongService", "method"))
    List<MethodDescriptor<?, ?>> methods = Collections.singletonList(null);

public class ServiceDescriptorTest {
    error.contains("wrongService");
import org.junit.runners.JUnit4;
import static org.junit.Assert.assertThrows;
  public void failsOnNonDuplicateNames() {
        MethodDescriptor.<Void, Void>newBuilder()
          .setType(MethodType.UNARY)
  }
  @Test
        () -> new ServiceDescriptor("name", descriptors));
          .setType(MethodType.UNARY)

          .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
        () -> new ServiceDescriptor(null, methods));
    assertTrue(toString.contains("package.service/methodTwo"));

 * See the License for the specific language governing permissions and
  }
import io.grpc.MethodDescriptor.MethodType;
    NullPointerException e = assertThrows(NullPointerException.class,
          .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
          .build(),
  @Test
/**
import org.junit.runner.RunWith;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    List<MethodDescriptor<?, ?>> descriptors = Arrays.<MethodDescriptor<?, ?>>asList(
          .build(),
        MethodDescriptor.<Void, Void>newBuilder()
            "methodTwo"))
    NullPointerException e = assertThrows(NullPointerException.class,
          .setType(MethodType.UNARY)
  }
 * Tests for {@link ServiceDescriptor}.
          .build());
    error.contains("fooService");
          .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
        () -> new ServiceDescriptor("fooService", descriptors));
        MethodDescriptor.<Void, Void>newBuilder()
          .setType(MethodType.UNARY)
 * Licensed under the Apache License, Version 2.0 (the "License");
 *     http://www.apache.org/licenses/LICENSE-2.0
    IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
    ServiceDescriptor descriptor = new ServiceDescriptor("package.service",

          .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
import java.util.Collections;
          .build());
/*
