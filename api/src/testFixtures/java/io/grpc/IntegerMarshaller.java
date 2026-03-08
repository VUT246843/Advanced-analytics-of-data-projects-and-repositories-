 * Unless required by applicable law or agreed to in writing, software
  public InputStream stream(Integer value) {
    return StringMarshaller.INSTANCE.stream(value.toString());

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
 * Copyright 2015 The gRPC Authors
import java.io.InputStream;
  public Integer parse(InputStream stream) {

  }
public class IntegerMarshaller implements MethodDescriptor.Marshaller<Integer> {
 * you may not use this file except in compliance with the License.
 * limitations under the License.
 *
}
  public static final IntegerMarshaller INSTANCE = new IntegerMarshaller();
 * See the License for the specific language governing permissions and
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
 *

 *     http://www.apache.org/licenses/LICENSE-2.0
/*
    return Integer.valueOf(StringMarshaller.INSTANCE.parse(stream));
  @Override

 *
package io.grpc;
  }
/** Marshalls decimal-encoded integers. */

