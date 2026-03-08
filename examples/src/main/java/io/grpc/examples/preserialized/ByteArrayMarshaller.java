 * A marshaller that produces a byte[] instead of decoding into typical POJOs. It can be used for
  }
import java.io.ByteArrayInputStream;
import io.grpc.MethodDescriptor;
 * See the License for the specific language governing permissions and
 */
 * any message type.
    }

 * Unless required by applicable law or agreed to in writing, software

  }
    return new ByteArrayInputStream(b);
 */
      throw new RuntimeException(ex);

import java.io.InputStream;
  public InputStream stream(byte[] b) {
  public byte[] parse(InputStream stream) {
package io.grpc.examples.preserialized;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import com.google.common.io.ByteStreams;
/**
 * You may obtain a copy of the License at
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
  @Override
 * you may not use this file except in compliance with the License.
 * Copyright 2023 The gRPC Authors
final class ByteArrayMarshaller implements MethodDescriptor.Marshaller<byte[]> {
    } catch (IOException ex) {
import java.io.IOException;
 *
 * limitations under the License.

 *
    try {
  @Override
}
 * Licensed under the Apache License, Version 2.0 (the "License");
      return ByteStreams.toByteArray(stream);
/*
 * distributed under the License is distributed on an "AS IS" BASIS,
