    MethodDescriptor<String, String> md3 = MethodDescriptor.<String, String>newBuilder()
        .setType(MethodType.UNARY)
 */
import org.junit.runners.JUnit4;
public class MethodDescriptorTest {
    assertFalse(descriptor.isIdempotent());
    assertEquals(MethodType.CLIENT_STREAMING, descriptor.getType());
  @Test
        .setType(MethodType.SERVER_STREAMING)

  @Test
    // it's because toBuilder explicitly copied it.
    Marshaller<Void> marshaller = TestMethodDescriptors.voidMarshaller();
        .build();
  }

        .setType(MethodType.UNARY)
  }
import static org.junit.Assert.assertNotEquals;
        .setType(MethodType.UNARY)
    MethodDescriptor<String, String> descriptor = MethodDescriptor.<String, String>newBuilder()
        .setSafe(true)
    assertEquals("package.service/method", descriptor.getFullMethodName());
    MethodDescriptor<String, String> descriptor = MethodDescriptor.<String, String>newBuilder()
    String toString = descriptor.toString();
        .setFullMethodName("foo/bar")
        .setIdempotent(true)
    assertTrue(descriptor.isIdempotent());
        .setRequestMarshaller(new StringMarshaller())
  @Test
        descriptor.toBuilder().setIdempotent(true).build();
        .build();
        IntegerMarshaller.INSTANCE,
 * Licensed under the Apache License, Version 2.0 (the "License");

        .setRequestMarshaller(new StringMarshaller())
    assertFalse(descriptor.isSafe());
        .build();
        IntegerMarshaller.INSTANCE).build();
import static org.junit.Assert.assertNull;
        .setType(MethodType.UNARY)
        .setType(MethodType.UNARY)
  }
        .build();
        .setType(MethodType.UNARY)
        .setRequestMarshaller(StringMarshaller.INSTANCE)
        .setResponseMarshaller(StringMarshaller.INSTANCE)
        .setRequestMarshaller(StringMarshaller.INSTANCE)
    assertNotEquals(md1.isIdempotent(), defaults.isIdempotent());
  }

    // All other fields should staty the same
 */
        .setRequestMarshaller(StringMarshaller.INSTANCE)

 * You may obtain a copy of the License at
    assertTrue(md1.isSampledToLocalTracing());
  public void toStringTest() {
  public void safeAndNonUnary() {
    assertTrue(md.getBareMethodName().isEmpty());

 * See the License for the specific language governing permissions and
  @Test
        .setRequestMarshaller(new StringMarshaller())
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertTrue(toString.contains("schemaDescriptor=java.lang.Object"));
@RunWith(JUnit4.class)
    assertTrue(toString.contains("responseMarshaller=io.grpc.StringMarshaller"));
        .build();
    assertFalse(descriptor.isIdempotent());
        .setSampledToLocalTracing(true)
    assertTrue(md2.isSampledToLocalTracing());
    // Verify that the builder correctly copied over the values
    assertTrue(descriptor.isSafe());
    assertTrue(newDescriptor.isSafe());
    MethodDescriptor<String, String> descriptor = MethodDescriptor.<String, String>newBuilder()
        .setResponseMarshaller(new StringMarshaller())


        .setFullMethodName("package.service/method")
  @Test
    // Create a new descriptor by setting safe to true
    MethodDescriptor<String, String> newDescriptor = descriptor.toBuilder().setSafe(true).build();
    assertTrue(newDescriptor.isIdempotent());
        .setSampledToLocalTracing(true)

    MethodDescriptor<?, ?> md = MethodDescriptor.newBuilder(marshaller, marshaller)

  public void idempotent() {
        .setSampledToLocalTracing(true)
  }
 *
        .setType(MethodType.UNARY)

        .build();
 * Copyright 2016 The gRPC Authors
  public void getBareMethodName_returnsEmptyStringWithMethodMissing() {
        .setFullMethodName("package.service/method")
        .build();
    MethodDescriptor<String, String> md1 = MethodDescriptor.<String, String>newBuilder()
    assertNotEquals(md1.isSampledToLocalTracing(), defaults.isSampledToLocalTracing());
    assertFalse(md3.isSampledToLocalTracing());
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
    MethodDescriptor<String, String> md1 = MethodDescriptor.<String, String>newBuilder()
        .build();
        .setFullMethodName("package.service/method")

        .setRequestMarshaller(new StringMarshaller())
        .setResponseMarshaller(new StringMarshaller())
    MethodDescriptor<String, String> newDescriptor =
import io.grpc.MethodDescriptor.Marshaller;
  public void getServiceName_extractsService() {
  public void getBareMethodName_returnsNull() {
    assertEquals("package.service/method", newDescriptor.getFullMethodName());
  public void safeImpliesIdempotent() {
        .setResponseMarshaller(StringMarshaller.INSTANCE)

    MethodDescriptor<String, String> md2 = md1.toBuilder()
        .setResponseMarshaller(new StringMarshaller())
    MethodDescriptor<?, ?> md = MethodDescriptor.newBuilder(marshaller, marshaller)
    Marshaller<Void> marshaller = TestMethodDescriptors.voidMarshaller();
  }
        .build();
        .setFullMethodName("package.service/method2")
    Marshaller<Void> marshaller = TestMethodDescriptors.voidMarshaller();
        .setRequestMarshaller(new StringMarshaller())
        .setFullMethodName("package.service/method")
    descriptor = descriptor.toBuilder().setIdempotent(false).build();
package io.grpc;
        .setFullMethodName("foo-bar")
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
        .setFullMethodName("package.service/method")
import io.grpc.testing.TestMethodDescriptors;
        .setType(MethodType.SERVER_STREAMING)
import io.grpc.MethodDescriptor.MethodType;
    MethodDescriptor<String, String> defaults = MethodDescriptor.<String, String>newBuilder()
    // All other fields should staty the same
    assertSame(md1.getFullMethodName(), md2.getFullMethodName());

    assertFalse(descriptor.isSafe());
        .build();
    MethodDescriptor<?, ?> md = MethodDescriptor.newBuilder(marshaller, marshaller)
        .build();
        .build();
        .build();
        .setFullMethodName("package.service/method")
    // Create a new descriptor by setting idempotent to true
    assertTrue(toString.contains("MethodDescriptor"));
  public void getServiceName_returnsNull() {
    assertTrue(newDescriptor.isSafe());
import static junit.framework.TestCase.assertSame;
    Marshaller<Void> marshaller = TestMethodDescriptors.voidMarshaller();
  @Test
        .setType(MethodType.CLIENT_STREAMING)
        .setFullMethodName("foo/bar")


  }

import org.junit.runner.RunWith;
  public void toBuilderTest() {
 *
  @Test
    // Verify that we are not using any default builder values, so if md1 and md2 matches,
        .setResponseMarshaller(new StringMarshaller())
    assertEquals(MethodType.UNARY, newDescriptor.getType());
    assertTrue(md4.isSampledToLocalTracing());
        .build();
        .setType(MethodType.SERVER_STREAMING)
    assertNull(md.getBareMethodName());
    assertSame(IntegerMarshaller.INSTANCE, md2.getResponseMarshaller());
        .setRequestMarshaller(new StringMarshaller())
  @Test
    // Verify it does not throw

        .setIdempotent(true)
    MethodDescriptor<Integer, Integer> md2 = md1.toBuilder(
 *
        .setSafe(true)
    assertFalse(descriptor.isIdempotent());
    assertEquals(md1.isIdempotent(), md2.isIdempotent());
import static org.junit.Assert.assertTrue;
        .setFullMethodName("foo/")
    MethodDescriptor<?, ?> md = MethodDescriptor.newBuilder(marshaller, marshaller)

    assertNull(md.getServiceName());
        .setFullMethodName("package.service/method2")
  }
/**
/*
 * you may not use this file except in compliance with the License.
    assertEquals("foo", md.getServiceName());

    assertSame(md1.getType(), md2.getType());
  @Test
    assertEquals(MethodType.SERVER_STREAMING, newDescriptor.getType());
    assertEquals("bar", md.getBareMethodName());
  public void sampledToLocalTracing() {
        .setSafe(true)
  @Test
  public void createMethodDescriptor() {
        .setSchemaDescriptor(new Object())
        .setResponseMarshaller(new StringMarshaller())


        .setType(MethodType.SERVER_STREAMING)
    assertTrue(toString.contains("safe=true"));
    assertEquals("package.service/method", newDescriptor.getFullMethodName());
        .build();
    Marshaller<Void> marshaller = TestMethodDescriptors.voidMarshaller();
        .setRequestMarshaller(new StringMarshaller())
  public void safe() {
    assertNotEquals(md1.isSafe(), defaults.isSafe());
    assertEquals(md1.isSampledToLocalTracing(), md2.isSampledToLocalTracing());
        .setSchemaDescriptor(new Object())
        .setType(MethodType.UNARY)

        .build();
        .setFullMethodName("package.service/method")

    assertNotEquals(md1.getSchemaDescriptor(), defaults.getSchemaDescriptor());

  public void getBareMethodName_extractsMethod() {
    MethodDescriptor<String, String> md4 = md3.toBuilder()
        .setResponseMarshaller(new StringMarshaller())
        .setFullMethodName("package.service/method")
        .setFullMethodName("package.service/method")
  }
  }
        .setResponseMarshaller(new StringMarshaller())
 * Tests for {@link MethodDescriptor}.
    assertFalse(descriptor.isSafe());
        .setFullMethodName("foo-bar")
        .build();
  @Test
    assertTrue(toString.contains("sampledToLocalTracing=true"));
    assertSame(md1.getSchemaDescriptor(), md2.getSchemaDescriptor());

    assertSame(IntegerMarshaller.INSTANCE, md2.getRequestMarshaller());
    assertTrue(toString.contains("idempotent=true"));
    assertEquals(md1.isSafe(), md2.isSafe());
        .setType(MethodType.UNARY)
import static org.junit.Assert.assertFalse;
        .setResponseMarshaller(StringMarshaller.INSTANCE)
import org.junit.Test;

}
    MethodDescriptor<String, String> descriptor = MethodDescriptor.<String, String>newBuilder()
  }
    MethodDescriptor<?, ?> md = MethodDescriptor.newBuilder(marshaller, marshaller)
    assertTrue(toString.contains("requestMarshaller=io.grpc.StringMarshaller"));
        .setType(MethodType.UNARY)
    MethodDescriptor<String, String> newDescriptor = descriptor.toBuilder().setSafe(true).build();
    assertTrue(toString.contains("fullMethodName=package.service/method"));
  @Test
  }
import static org.junit.Assert.assertEquals;
        .setSampledToLocalTracing(true)

    MethodDescriptor<String, String> descriptor = MethodDescriptor.<String, String>newBuilder()

 * limitations under the License.
    assertTrue(toString.contains("type=UNARY"));
    // Same method name as md1, but not setting sampledToLocalTracing
    MethodDescriptor<String, String> descriptor = MethodDescriptor.<String, String>newBuilder()
        .setFullMethodName("package.service/method")


