
/** Marshalls UTF-8 encoded strings. */
 * See the License for the specific language governing permissions and
  }
public class StringMarshaller implements MethodDescriptor.Marshaller<String> {

  public String parse(InputStream stream) {

 *
import java.io.ByteArrayInputStream;
  public static StringMarshaller INSTANCE = new StringMarshaller();
import java.io.IOException;

    } catch (IOException ex) {
import static java.nio.charset.StandardCharsets.UTF_8;
  }
    try {
 */
    }
 * Copyright 2015 The gRPC Authors
}
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 * limitations under the License.

import com.google.common.io.ByteStreams;
 * You may obtain a copy of the License at
  @Override
 * Unless required by applicable law or agreed to in writing, software
  public InputStream stream(String value) {

 * you may not use this file except in compliance with the License.
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
import java.io.InputStream;
      return new String(ByteStreams.toByteArray(stream), UTF_8);
    return new ByteArrayInputStream(value.getBytes(UTF_8));
/*
package io.grpc;
      throw new RuntimeException(ex);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
