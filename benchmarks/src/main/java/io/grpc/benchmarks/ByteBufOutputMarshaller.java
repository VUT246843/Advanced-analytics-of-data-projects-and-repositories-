 * Copyright 2016 The gRPC Authors
  }
    }
  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
  public static final EmptyByteBuf EMPTY_BYTE_BUF =
      stream.skip(stream.available());

    } catch (IOException ioe) {
 * limitations under the License.

import io.netty.buffer.ByteBuf;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *     http://www.apache.org/licenses/LICENSE-2.0
    return new ByteBufInputStream(value);
 * distributed under the License is distributed on an "AS IS" BASIS,

/**

package io.grpc.benchmarks;
      // so just skip copying it.
public class ByteBufOutputMarshaller implements MethodDescriptor.Marshaller<ByteBuf> {
 * Unless required by applicable law or agreed to in writing, software
 * Simple {@link io.grpc.MethodDescriptor.Marshaller} for Netty's {@link ByteBuf}.

      return EMPTY_BYTE_BUF;

  }
}
import io.netty.buffer.PooledByteBufAllocator;
import java.io.IOException;
import io.grpc.MethodDescriptor;
      new EmptyByteBuf(PooledByteBufAllocator.DEFAULT);
  @Override
 *
 *
 */
      // We don't do anything with the message and it's already been read into buffers
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
/*
  public ByteBuf parse(InputStream stream) {
 *
 */
    try {
  public InputStream stream(ByteBuf value) {
      throw new RuntimeException(ioe);
 * you may not use this file except in compliance with the License.
import java.io.InputStream;
import io.netty.buffer.EmptyByteBuf;
