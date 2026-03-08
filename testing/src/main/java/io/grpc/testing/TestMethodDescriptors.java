 * @since 1.1.0
public final class TestMethodDescriptors {

 */
    return MethodDescriptor.<Void, Void>newBuilder()
 * limitations under the License.
      return new ByteArrayInputStream(new byte[]{});
  /**
import io.grpc.MethodDescriptor;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
        .build();

  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
    public InputStream stream(Void value) {
   *
    @Override
 * you may not use this file except in compliance with the License.
package io.grpc.testing;

   *

import io.grpc.MethodDescriptor.MethodType;
    }
/*
    @Override

  private TestMethodDescriptors() {}
 * You may obtain a copy of the License at
        .setRequestMarshaller(TestMethodDescriptors.voidMarshaller())
 * See the License for the specific language governing permissions and
 * Copyright 2017 The gRPC Authors
   */
   * null objects.
  public static MethodDescriptor<Void, Void> voidMethod() {
        .setFullMethodName(MethodDescriptor.generateFullMethodName("service_foo", "method_bar"))
 */
 * a descriptor, but don't really care how it works.
/**


        .setType(MethodType.UNARY)
  private static final class NoopMarshaller implements MethodDescriptor.Marshaller<Void> {
  }
  }
   * Creates a new marshaller that does nothing.
      return null;
    return new NoopMarshaller();
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @since 1.1.0
 *
 *
    public Void parse(InputStream stream) {
  public static MethodDescriptor.Marshaller<Void> voidMarshaller() {
        .setResponseMarshaller(TestMethodDescriptors.voidMarshaller())
 * A collection of method descriptor constructors useful for tests.  These are useful if you need
   */
   * Creates a new method descriptor that always creates zero length messages, and always parses to
  }
   * @since 1.1.0
 *
 * Unless required by applicable law or agreed to in writing, software
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
 *
}
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
